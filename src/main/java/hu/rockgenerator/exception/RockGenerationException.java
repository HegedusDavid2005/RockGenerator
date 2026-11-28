package hu.rockgenerator.exception;

public class RockGenerationException extends RuntimeException {

    public RockGenerationException(String message) {
        super(message);
    }

    public RockGenerationException(String message, Throwable cause) {
        super(message, cause);
    }
}