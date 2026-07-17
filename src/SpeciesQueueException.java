/**
 * Represents a custom unchecked exception for the SpeciesQueue.
 * This is the base exception class for all SpeciesQueue-related errors.
 */
public class SpeciesQueueException extends RuntimeException {

    /**
     * Constructs a new SpeciesQueueException with no detail message.
     */
    public SpeciesQueueException() {
        super();
    }

    /**
     * Constructs a new SpeciesQueueException with the specified detail message.
     *
     * @param message the detail message explaining the exception
     */
    public SpeciesQueueException(String message) {
        super(message);
    }

    /**
     * Constructs a new SpeciesQueueException with the specified detail message and cause.
     *
     * @param message the detail message explaining the exception
     * @param cause   the underlying cause of the exception
     */
    public SpeciesQueueException(String message, Throwable cause) {
        super(message, cause);
    }
}