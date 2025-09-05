package Datos;

import EntradaSalida.Consola;
import Excepciones.ValorInvalidoException;

public class Bono<T> extends ActivoFinanciero<T> {
    
    private double interesAnual;
    private double precioMercado;

//------------------------------------- CONSTRUCTOR -------------------------------------
    public Bono() throws ValorInvalidoException{
        super();
        this.interesAnual = interesAnual;
        this.precioMercado = precioMercado;
    }

//---------------------------------- GETTERS Y SETTERS ----------------------------------
    public double getInteresAnual() {
        return interesAnual;
    }

    public void setInteresAnual(double interesAnual) throws ValorInvalidoException{
        
        if (interesAnual <= 0) {
            throw new ValorInvalidoException("El valor intereses Anual debe ser mayor a 0.");
        }
        
        this.interesAnual = interesAnual;
    }

    public double getPrecioMercado() {
        return precioMercado;
    }

    public void setPrecioMercado(double precioMercado) throws ValorInvalidoException{
        
        if (precioMercado <= 0) {
            throw new ValorInvalidoException("El valor del Precio  del Mercado debe ser mayor a 0.");
        }
        
        this.precioMercado = precioMercado;
    }
    
//----------------------------------- METODO HEREDADO ------------------------------------
    public double calcularRendimiento() {
        return (interesAnual/precioMercado)*100;
    }
    
    @Override
    public int compararValor(T otro) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
//--------------------------------------- MOSTRAR ---------------------------------------
    @Override
    public String toString() {
        return "Bono: " + super.toString() + ", Interés Anual: " + interesAnual + "%";
    }

//--------------------------------------- INGRESO DATOS ---------------------------------------
    public void ingresoDatos() throws ValorInvalidoException {
        super.ingresoDatos();
        ingresoInteresAnual();
        ingresoPrecioMercado();

    }

    public void ingresoInteresAnual() throws ValorInvalidoException {
        double interesA = 0;
        Consola.mostrarMensaje("Interes Anual: ");
        interesA = Consola.leerPtoFlotante();
        setInteresAnual(interesA);
    }

    public void ingresoPrecioMercado() throws ValorInvalidoException {
        double precio = 0;
        Consola.mostrarMensaje("Precio del Mercado: ");
        precio = Consola.leerPtoFlotante();
        setPrecioMercado(precio);
    }

    

}
