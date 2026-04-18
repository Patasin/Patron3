package Decoradores;
import Componente.PC;

public class RAMDecorator extends PCDecorator {

    public RAMDecorator(PC pcWrapper) {
        super(pcWrapper);
    }

    @Override
    public String getDescripcion() {
        return super.getDescripcion() + " + 32GB de RAM";
    }

    @Override
    public double getPrecio() {
        return super.getPrecio() + 95000.0;
    }
}