package Excepciones;


public class TipoActivoInvalidoException extends Exception{

    public TipoActivoInvalidoException() {
    }
    
    public TipoActivoInvalidoException(String mensaje) {
        super(mensaje);
    }
    
}
