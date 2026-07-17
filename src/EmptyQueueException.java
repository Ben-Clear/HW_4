/**
 * An exception thrown when attempting to perform an operation
 * (like remove or peek) on an empty SpeciesQueue.
 * This class inherits from SpeciesQueueException.
 */
public class EmptyQueueException extends SpeciesQueueException {

    /**
     * Constructs a new EmptyQueueException with no detail message.
     */
    public EmptyQueueException() {
        super();
    }

    /**
     * Constructor that accepts a custom error message.
     *
     * @param message the detail message explaining the exception
     */
    public EmptyQueueException(String message) {
        super(message);
    }

    /**
     * Constructor that accepts a custom error message and the cause of the exception.
     *
     * @param message the detail message explaining the exception
     * @param cause   the underlying cause of the exception
     */
    public EmptyQueueException(String message, Throwable cause) {
        super(message, cause);
    }
}