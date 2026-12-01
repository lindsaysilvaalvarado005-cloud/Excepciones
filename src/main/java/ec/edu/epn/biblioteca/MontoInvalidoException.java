package ec.edu.epn.biblioteca;

public class MontoInvalidoException extends RuntimeException{
    public MontoInvalidoException(String mensaje) {
        super(mensaje);
    }
}
