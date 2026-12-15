package week03.day1215.DiyException;

public class AgeoutException extends RuntimeException {
    public AgeoutException() {
    }

    public AgeoutException(String message) {
        super(message);
    }
}
