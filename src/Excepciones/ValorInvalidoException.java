package Excepciones;


public class ValorInvalidoException extends Exception {

    public ValorInvalidoException() {
    }
    
    public ValorInvalidoException(String mensaje) {
        super(mensaje);
    }
    
}
