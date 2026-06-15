package fello.miage;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * Main du micro-service Badge (mouvement 4).
 * <ul>
 *     <li>{@link SpringBootApplication} : point d'entrée Spring Boot</li>
 *     <li>{@link EnableDiscoveryClient} : enregistrement du service dans Eureka</li>
 * </ul>
 */
@SpringBootApplication
@EnableDiscoveryClient
public class BadgeApplication {
    public static void main(String[] args) {
        SpringApplication.run(BadgeApplication.class, args);
    }
}
