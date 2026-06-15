package fello.miage.requests;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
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
public class AssocierBadgeRequest {

    @Schema(description = "Numéro du badge à associer")
    @NotNull
    private Integer numero;

    @Schema(description = "Email de l'utilisateur propriétaire à associer au badge")
    @NotBlank
    @Email
    private String email_utilisateur;
}
