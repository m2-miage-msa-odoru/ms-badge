package fello.miage.messaging.events;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BadgeageCreatedEvent {
    private Integer numero_badge;
    private String id_cours;
    private String email_utilisateur;
}
