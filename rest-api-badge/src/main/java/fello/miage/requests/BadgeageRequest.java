package fello.miage.requests;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class BadgeageRequest {

    @Schema(description = "Numéro du badge utilisé pour badger")
    @NotNull
    private Integer numero_badge;

    @Schema(description = "Identifiant du cours suivi")
    @NotBlank
    private String id_cours;
    // L'email du propriétaire n'est PAS fourni : il est déduit du numéro de badge.
}
