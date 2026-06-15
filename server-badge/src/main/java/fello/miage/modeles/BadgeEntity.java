package fello.miage.modeles;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Entity
@Table(name = "badge")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BadgeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Column(nullable = false, unique = true)
    private Integer numero;

    /** Email de l'utilisateur propriétaire ; null tant que le badge n'est pas attribué. */
    @Column(name = "email_utilisateur")
    private String email_utilisateur;
}
