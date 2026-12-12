/**
 * Exception levee lorsqu'une donnee saisie ou une regle metier n'est pas respectee.
 */
public class DonneeInvalideException extends Exception {
    public DonneeInvalideException(String message) {
        super(message);
    }
}
