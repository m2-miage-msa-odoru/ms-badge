package fello.miage.endpoints;

import fello.miage.requests.AssocierBadgeRequest;
import fello.miage.requests.BadgeRequest;
import fello.miage.requests.BadgeageRequest;
import fello.miage.responses.BadgeDTO;
import fello.miage.responses.BadgeageDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/badges")
public interface BadgeEndpoint {

    @Operation(description = "Enregistre un nouveau badge à partir du numéro fourni. "
            + "Le numéro doit être unique en base. Le propriétaire (email_utilisateur) est null à la création.")
    @ApiResponse(responseCode = "201", description = "Badge créé")
    @ApiResponse(responseCode = "409", description = "Un badge avec ce numéro existe déjà")
    @ResponseStatus(code = HttpStatus.CREATED)
    @PostMapping("/")
    BadgeDTO enregistrerBadge(@RequestBody BadgeRequest badge);

    @Operation(description = "Liste tous les badges enregistrés.")
    @ApiResponse(responseCode = "200", description = "Liste des badges")
    @ResponseStatus(code = HttpStatus.OK)
    @GetMapping("/")
    List<BadgeDTO> listerBadges();

    @Operation(description = "Associe un propriétaire (email_utilisateur) au badge identifié par son numéro.")
    @ApiResponse(responseCode = "200", description = "Propriétaire associé")
    @ApiResponse(responseCode = "404", description = "Badge introuvable")
    @ResponseStatus(code = HttpStatus.OK)
    @PutMapping("/proprietaire")
    BadgeDTO associerProprietaire(@RequestBody AssocierBadgeRequest request);

    @Operation(description = "Récupère un badge par son numéro.")
    @ApiResponse(responseCode = "200", description = "Badge trouvé")
    @ApiResponse(responseCode = "404", description = "Badge introuvable")
    @ResponseStatus(code = HttpStatus.OK)
    @GetMapping("/{numero}")
    BadgeDTO getBadgeByNumero(@PathVariable("numero") Integer numero);

    @Operation(description = "Enregistre une action de badgeage (présence à un cours). "
            + "L'email du propriétaire est déduit du numéro de badge.")
    @ApiResponse(responseCode = "201", description = "Badgeage enregistré")
    @ApiResponse(responseCode = "404", description = "Badge introuvable")
    @ResponseStatus(code = HttpStatus.CREATED)
    @PostMapping("/badgeages")
    BadgeageDTO enregistrerBadgeage(@RequestBody BadgeageRequest request);
}
