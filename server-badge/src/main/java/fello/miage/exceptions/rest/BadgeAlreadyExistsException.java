package fello.miage.exceptions.rest;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * Levée lorsqu'un badge avec le même numéro existe déjà en base
 * (le numéro doit être unique).
 */
@ResponseStatus(HttpStatus.CONFLICT)
public class BadgeAlreadyExistsException extends RuntimeException {
    public BadgeAlreadyExistsException(String message) {
        super(message);
    }
}
