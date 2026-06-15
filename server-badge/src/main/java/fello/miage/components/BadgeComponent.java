package fello.miage.components;

import fello.miage.exceptions.technical.BadgeNotFoundException;
import fello.miage.modeles.BadgeEntity;
import fello.miage.modeles.BadgeageEntity;
import fello.miage.repositories.BadgeRepository;
import fello.miage.repositories.BadgeageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class BadgeComponent {
    private final BadgeRepository badgeRepository;
    private final BadgeageRepository badgeageRepository;

    public boolean existsByNumero(Integer numero) {
        return badgeRepository.existsByNumero(numero);
    }

    public BadgeEntity save(BadgeEntity badge) {
        return badgeRepository.save(badge);
    }

    public List<BadgeEntity> findAll() {
        return (List<BadgeEntity>) badgeRepository.findAll();
    }

    public BadgeEntity findByNumero(Integer numero) {
        return badgeRepository.findByNumero(numero)
                .orElseThrow(() -> new BadgeNotFoundException("Badge introuvable pour le numéro " + numero));
    }

    public BadgeageEntity saveBadgeage(BadgeageEntity badgeage) {
        return badgeageRepository.save(badgeage);
    }
}
