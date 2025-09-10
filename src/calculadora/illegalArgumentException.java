package calculadora;

public class illegalArgumentException extends Exception {
    private static final long serialVersionUID = 1L;
    
    public illegalArgumentException(String message) {
        super(message);
    }
}