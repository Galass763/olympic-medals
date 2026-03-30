package sn.uam.olympic_medals.exception;

// Exception levée lorsqu'une ressource n'est pas trouvée en base (404 Not Found)
// Exemples: pays non trouvé, athlète inexistant, compétition introuvable
public class ResourceNotFoundException extends RuntimeException {
    
    public ResourceNotFoundException(String message) {
        super(message);
    }
}