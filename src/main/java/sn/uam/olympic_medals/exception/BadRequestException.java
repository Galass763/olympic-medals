package sn.uam.olympic_medals.exception;

// Exception levée pour une requête invalide (400 Bad Request)
// Exemples: date de fin avant date de début, données manquantes, etc.
public class BadRequestException extends RuntimeException {
    
    public BadRequestException(String message) {
        super(message);  // Transmet le message à la classe parente
    }
}