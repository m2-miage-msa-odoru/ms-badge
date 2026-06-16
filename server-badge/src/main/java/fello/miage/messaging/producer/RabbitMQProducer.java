package fello.miage.messaging.producer;

import fello.miage.messaging.config.RabbitMQConfig;
import fello.miage.messaging.events.BadgeageCreatedEvent;
import fello.miage.modeles.BadgeageEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RabbitMQProducer {

    private final RabbitTemplate rabbitTemplate;

    public void publishBadgeageCreated(BadgeageEntity badgeage) {
        BadgeageCreatedEvent event = BadgeageCreatedEvent.builder()
                .numero_badge(badgeage.getNumero_badge())
                .id_cours(badgeage.getId_cours())
                .email_utilisateur(badgeage.getEmail_utilisateur())
                .build();
        rabbitTemplate.convertAndSend(
                RabbitMQConfig.BADGE_EXCHANGE,
                RabbitMQConfig.RK_BADGEAGE_CREATED,
                event);
    }
}
