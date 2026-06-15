package fello.miage.modeles;

import jakarta.persistence.*;
import lombok.*;

/**
 * Enregistre une action de badgeage (présence d'un adhérent à un cours).
 */
@Entity
@Table(name = "badgeage")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BadgeageEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "numero_badge")
    private Integer numero_badge;

    @Column(name = "id_cours")
    private String id_cours;

    @Column(name = "email_utilisateur")
    private String email_utilisateur;
}
