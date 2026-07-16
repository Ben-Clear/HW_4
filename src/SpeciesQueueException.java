public class SpeciesQueueException extends RuntimeException {

    /**
     * Default constructor for SpeciesQueueException.
     */
    public SpeciesQueueException() {
        super();
    }

    /**
     * Constructor that accepts a custom error message.
     *
     * @param message the detail message explaining the exception
     */
    public SpeciesQueueException(String message) {
        super(message);
    }

    /**
     * Constructor that accepts a custom error message and the cause of the exception.
     *
     * @param message the detail message explaining the exception
     * @param cause   the underlying cause of the exception
     */
    public SpeciesQueueException(String message, Throwable cause) {
        super(message, cause);
    }
}