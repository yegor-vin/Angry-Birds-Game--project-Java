package Exceptions;

/**
 * Exception thrown when invalid parameters are provided for level creation.
 * This exception is used to indicate that one or more level configuration
 * values (such as number of birds, pigs, or obstacles) are invalid,
 * typically when they are negative.
 */
public class IllegalLevelParameterException extends Exception {
    /**
     * Constructs a new exception with the specified detail message.
     *
     * @param message the detail message explaining the reason for the exception
     */
    public IllegalLevelParameterException(String message) {
        super(message);
    }
}
