package Decoradores;
import Componente.PC;

public abstract class PCDecorator implements PC {
    protected PC pcWrapper;

    public PCDecorator(PC pcWrapper) {
        this.pcWrapper = pcWrapper;
    }

    @Override
    public String getDescripcion() {
        return pcWrapper.getDescripcion();
    }

    @Override
    public double getPrecio() {
        return pcWrapper.getPrecio();
    }
}