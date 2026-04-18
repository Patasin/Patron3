package Decoradores;
import Componente.PC;

public class CoolerDecorator extends PCDecorator {

    public CoolerDecorator(PC pcWrapper) {
        super(pcWrapper);
    }

    @Override
    public String getDescripcion() {
        return super.getDescripcion() + " + Cooler DeepCool AK400";
    }

    @Override
    public double getPrecio() {
        return super.getPrecio() + 45000.0;
    }
}
