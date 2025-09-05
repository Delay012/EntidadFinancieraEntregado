package Datos;

import EntradaSalida.Consola;
import Excepciones.ValorInvalidoException;

public class FondoComun<T> extends ActivoFinanciero<T> {
    
    //Porq la variable riesgo?
    private double valorCuotaActual;
    private int cantidadCuotas;

//------------------------------------- CONSTRUCTOR -------------------------------------
    public FondoComun() throws ValorInvalidoException{    
        super();
        this.valorCuotaActual = valorCuotaActual;
        this.cantidadCuotas = cantidadCuotas;
    }
    
//---------------------------------- GETTERS Y SETTERS ----------------------------------
    public double getValorCuotaActual() {
        return valorCuotaActual;
    }

    public void setValorCuotaActual(double valorCuotaActual) throws ValorInvalidoException{
        
        if (valorCuotaActual <= 0) {
            throw new ValorInvalidoException("El valor cuota actual debe ser mayor a 0.");
        }
        
        this.valorCuotaActual = valorCuotaActual;
    }

    public int getCantidadCuotas() {
        return cantidadCuotas;
    }

    public void setCantidadCuotas(int cantidadCuotas) throws ValorInvalidoException{
        
        if (cantidadCuotas <= 0) {
            throw new ValorInvalidoException("Las cantidades de cuotas debe ser mayor a 0.");
        }
        
        this.cantidadCuotas = cantidadCuotas;
    }   
    
//----------------------------------- METODO HEREDADO ------------------------------------
    public double calcularRendimiento() {
        double valorTotal = valorCuotaActual * cantidadCuotas;
        return ((valorTotal - valorNominal) / valorNominal) * 100;
    }
    
    @Override
    public int compararValor(T otro) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
//--------------------------------------- MOSTRAR ---------------------------------------
    @Override
    public String toString() {
        return "Fondo Común: " + super.toString() + "valor Cuota Actual: "+ valorCuotaActual + " cantidad Cuotas: " + cantidadCuotas + "%";
    }

//--------------------------------------- INGRESO DATOS ---------------------------------------
    public void ingresoDatos() throws ValorInvalidoException {
        super.ingresoDatos();
        ingresoVCA();
        ingresoCantCuotas();

    }

    public void ingresoVCA() throws ValorInvalidoException {
        double VCA = 0;
        Consola.mostrarMensaje("Valor Cuota Actual: ");
        VCA = Consola.leerPtoFlotante();
        setValorCuotaActual(VCA);
    }

    public void ingresoCantCuotas() throws ValorInvalidoException {
        int cantC = 0;
        Consola.mostrarMensaje("Cantidad Cuotas: ");
        cantC = Consola.leerInt();
        setCantidadCuotas(cantC);
    }

}
