package fello.miage.services;

import fello.miage.components.BadgeComponent;
import fello.miage.exceptions.rest.BadgeAlreadyExistsException;
import fello.miage.mappers.BadgeMapper;
import fello.miage.mappers.BadgeageMapper;
import fello.miage.messaging.producer.RabbitMQProducer;
import fello.miage.modeles.BadgeEntity;
import fello.miage.modeles.BadgeageEntity;
import fello.miage.requests.AssocierBadgeRequest;
import fello.miage.requests.BadgeRequest;
import fello.miage.requests.BadgeageRequest;
import fello.miage.responses.BadgeDTO;
import fello.miage.responses.BadgeageDTO;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class BadgeService {

    private final BadgeComponent badgeComponent;
    private final BadgeMapper badgeMapper;
    private final BadgeageMapper badgeageMapper;
    private final RabbitMQProducer rabbitMQProducer;

    /**
     * Enregistre un badge à partir du numéro fourni.
     * Le numéro doit être unique en base ; le propriétaire (email_utilisateur) est null à la création.
     */
    public BadgeDTO enregistrerBadge(BadgeRequest request) {
        // Vérifie l'unicité du numéro avant l'enregistrement
        if (badgeComponent.existsByNumero(request.getNumero())) {
            throw new BadgeAlreadyExistsException(
                    "Un badge avec le numéro " + request.getNumero() + " existe déjà.");
        }

        BadgeEntity toSave = BadgeEntity.builder()
                .numero(request.getNumero())
                .email_utilisateur(null)
                .build();

        return badgeMapper.toDTO(badgeComponent.save(toSave));
    }

    /** Liste tous les badges enregistrés. */
    public List<BadgeDTO> listerBadges() {
        return badgeComponent.findAll().stream()
                .map(badgeMapper::toDTO)
                .toList();
    }

    /**
     * Associe un propriétaire (email_utilisateur) au badge identifié par son numéro.
     * Lève une BadgeNotFoundException (404) si aucun badge ne porte ce numéro.
     */
    public BadgeDTO associerProprietaire(AssocierBadgeRequest request) {
        BadgeEntity badge = badgeComponent.findByNumero(request.getNumero());
        badge.setEmail_utilisateur(request.getEmail_utilisateur());
        return badgeMapper.toDTO(badgeComponent.save(badge));
    }

    /** Récupère un badge par son numéro (404 si introuvable). */
    public BadgeDTO getBadgeByNumero(Integer numero) {
        return badgeMapper.toDTO(badgeComponent.findByNumero(numero));
    }

    /**
     * Enregistre une action de badgeage.
     * L'email du propriétaire est déduit du numéro de badge (404 si le badge n'existe pas).
     */
    public BadgeageDTO enregistrerBadgeage(BadgeageRequest request) {
        BadgeEntity badge = badgeComponent.findByNumero(request.getNumero_badge());

        BadgeageEntity toSave = BadgeageEntity.builder()
                .numero_badge(request.getNumero_badge())
                .id_cours(request.getId_cours())
                .email_utilisateur(badge.getEmail_utilisateur())
                .build();

        BadgeageEntity saved = badgeComponent.saveBadgeage(toSave);

        // Publie un événement badgeage créé (alimente ms-stats)
        rabbitMQProducer.publishBadgeageCreated(saved);

        return badgeageMapper.toDTO(saved);
    }
}
