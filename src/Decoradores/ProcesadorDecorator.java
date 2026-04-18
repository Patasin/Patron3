package Decoradores;
import Componente.PC;

public class ProcesadorDecorator extends PCDecorator {
    
    public ProcesadorDecorator(PC pcWrapper) {
        super(pcWrapper);
    }

    @Override
    public String getDescripcion() {
        return super.getDescripcion() + " + Procesador Ryzen 7 5700X";
    }

    @Override
    public double getPrecio() {
        return super.getPrecio() + 250000.0; 
    }
}
