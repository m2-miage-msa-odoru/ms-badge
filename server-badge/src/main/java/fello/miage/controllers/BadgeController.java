package fello.miage.controllers;

import fello.miage.endpoints.BadgeEndpoint;
import fello.miage.requests.AssocierBadgeRequest;
import fello.miage.requests.BadgeRequest;
import fello.miage.requests.BadgeageRequest;
import fello.miage.responses.BadgeDTO;
import fello.miage.responses.BadgeageDTO;
import fello.miage.services.BadgeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class BadgeController implements BadgeEndpoint {

    private final BadgeService badgeService;

    @Override
    public BadgeDTO enregistrerBadge(BadgeRequest badge) {
        return badgeService.enregistrerBadge(badge);
    }

    @Override
    public List<BadgeDTO> listerBadges() {
        return badgeService.listerBadges();
    }

    @Override
    public BadgeDTO associerProprietaire(AssocierBadgeRequest request) {
        return badgeService.associerProprietaire(request);
    }

    @Override
    public BadgeDTO getBadgeByNumero(Integer numero) {
        return badgeService.getBadgeByNumero(numero);
    }

    @Override
    public BadgeageDTO enregistrerBadgeage(BadgeageRequest request) {
        return badgeService.enregistrerBadgeage(request);
    }
}
