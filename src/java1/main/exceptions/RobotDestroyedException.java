package java1.main.exceptions;

public class RobotDestroyedException extends RuntimeException {
    public RobotDestroyedException(String message) {
        super(message);
    }
}