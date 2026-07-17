/**
 * An exception thrown when an invalid input, such as a null element,
 * is provided to the SpeciesQueue.
 * This class inherits from SpeciesQueueException.
 */
public class InvalidInputException extends SpeciesQueueException {

    /**
     * Default constructor for InvalidInputException.
     * Constructs a new exception with null as its detail message.
     */
    public InvalidInputException() {
        super();
    }

    /**
     * Constructs a new InvalidInputException with the specified detail message.
     *
     * @param message the detail message explaining the reason for the exception
     */
    public InvalidInputException(String message) {
        super(message);
    }

    /**
     * Constructs a new InvalidInputException with the specified detail message and cause.
     *
     * @param message the detail message explaining the reason for the exception
     * @param cause   the underlying cause of the exception
     */
    public InvalidInputException(String message, Throwable cause) {
        super(message, cause);
    }
}
