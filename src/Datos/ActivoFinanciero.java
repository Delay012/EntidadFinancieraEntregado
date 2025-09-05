package Datos;

import EntradaSalida.Consola;
import Principal.Operable;
import Excepciones.TipoActivoInvalidoException;
import Excepciones.ValorInvalidoException;

public abstract class ActivoFinanciero<T> implements Operable<T> {
    protected String nombre;
    protected double valorNominal;
    protected double valorActual;

//------------------------------------- CONSTRUCTOR -------------------------------------
    public ActivoFinanciero() throws ValorInvalidoException {
        this.nombre = nombre;
        this.valorNominal = valorNominal;
        this.valorActual = valorActual;
    }

//---------------------------------- GETTERS Y SETTERS ----------------------------------
    public String getNombre() {
        return nombre;
    }

    private void setNombre(String nombre) throws ValorInvalidoException{
        
        if (nombre == null || nombre.isEmpty()) {
            throw new ValorInvalidoException("El nombre no puede ser vacío.");
        }
        
        this.nombre = nombre;
    }

    public double getValorNominal() {
        return valorNominal;
    }

    private void setValorNominal(double valorNominal) throws ValorInvalidoException{
        
        if (valorNominal <= 0) {
            throw new ValorInvalidoException("El valor Nominal debe ser mayor a 0.");
        }
        
        this.valorNominal = valorNominal;
    }

    public double getValorActual() {
        return valorActual;
    }

    private void setValorActual(double valorActual) throws ValorInvalidoException{
        
        if (valorActual < 0) { //el valor puede ser 0
            throw new ValorInvalidoException("El valor Actual debe ser mayor a 0.");
        }
        
        this.valorActual = valorActual;
    }
    
//--------------------------- METODOS-RENDIMIENTOS-COMPARAR ----------------------------
    public abstract double calcularRendimiento();

    
    public int compararValor(ActivoFinanciero<T> otro) throws TipoActivoInvalidoException { // si no son del mismo tipo, lanzo excepción
    if (!this.getClass().equals(otro.getClass())) { //verificamos que los dos objetos tengan la misma clase real (no solo que los dos sean “algún ActivoFinanciero”)
        throw new TipoActivoInvalidoException(
            "No se pueden comparar: " + this.getClass().getSimpleName() +
            " con " + otro.getClass().getSimpleName()
        );
    }

    return Double.compare(this.getValorActual(), otro.getValorActual());
}


//--------------------------------------- MOSTRAR ---------------------------------------
    public void mostrarResumen() {
        System.out.println(toString());
    }

    @Override
    public String toString() {
        return  nombre + " [Nominal: " + valorNominal + ", Actual: " + valorActual + "]";
    }

//--------------------------------------- INGRESO DATOS ---------------------------------------    
    public void ingresoDatos() throws ValorInvalidoException{
        ingresoNombre();
        ingresoVN();
        ingresoVA();
        
    }
    
    public void ingresoNombre() throws ValorInvalidoException {
        String nom = " ";
        Consola.mostrarMensaje("Nombre: ");
        nom = Consola.leerString();
        setNombre(nom);
    }
    
    public void ingresoVN() throws ValorInvalidoException{
        double VN = 0;
        Consola.mostrarMensaje("Valor Nominal: ");
        VN = Consola.leerPtoFlotante();
        setValorNominal(VN);
    }

    public void ingresoVA() throws ValorInvalidoException {
        double VA = 0;
        Consola.mostrarMensaje("Valor Actual: ");
        VA = Consola.leerPtoFlotante();
        setValorActual(VA);
    }

}
