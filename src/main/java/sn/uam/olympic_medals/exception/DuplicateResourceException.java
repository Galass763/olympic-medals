package sn.uam.olympic_medals.exception;

// Exception levée lorsqu'une ressource avec un identifiant unique existe déjà (409 Conflict)
// Exemple: tentative de création d'un pays avec un code déjà existant
public class DuplicateResourceException extends RuntimeException {
    
    public DuplicateResourceException(String message) {
        super(message);
    }
}