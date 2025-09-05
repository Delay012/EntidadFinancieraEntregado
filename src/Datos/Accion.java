package Datos;

import EntradaSalida.Consola;
import Excepciones.ValorInvalidoException;

public class Accion<T> extends ActivoFinanciero<T> {

    private double dividendos;

//------------------------------------- CONSTRUCTOR -------------------------------------
    public Accion() throws ValorInvalidoException {
        super();
        this.dividendos = dividendos;
    }

//---------------------------------- GETTERS Y SETTERS ----------------------------------
    public double getDividendos() {
        return dividendos;
    }

    public void setDividendos(double dividendos) throws ValorInvalidoException {

        if (dividendos <= 0) {
            throw new ValorInvalidoException("El valor dividendos debe ser mayor a 0.");
        }

        this.dividendos = dividendos;
    }

//----------------------------------- METODO HEREDADO ------------------------------------
    public double calcularRendimiento() {
        return (valorActual - valorNominal) + dividendos;
    }
    
    @Override
    public int compararValor(T otro) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

//--------------------------------------- MOSTRAR ---------------------------------------
    @Override
    public String toString() {
        return "Acción: " + super.toString() + ", Dividendos: " + dividendos;
    }

//--------------------------------------- INGRESO DATOS ---------------------------------------
    public void ingresoDatos() throws ValorInvalidoException {
        super.ingresoDatos();
        ingresoDividendos();

    }

    public void ingresoDividendos() throws ValorInvalidoException {
        double divid = 0;
        Consola.mostrarMensaje("Dividendos: ");
        divid = Consola.leerPtoFlotante();
        setDividendos(divid);
    }

    
   

}
