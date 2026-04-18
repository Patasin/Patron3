package Componente;

public class PCBase implements PC {
    @Override
    public String getDescripcion() {
        return "PC Base (Gabinete, Motherboard y Fuente)";
    }

    @Override
    public double getPrecio() {
        return 300000.0;
    }
}
