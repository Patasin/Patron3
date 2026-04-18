package patron3;

import Componente.PC;
import Componente.PCBase;
import Decoradores.ProcesadorDecorator;
import Decoradores.RAMDecorator;
import Decoradores.CoolerDecorator;

public class Patron3 {

    public static void main(String[] args) {
        PC miSetup = new PCBase();
        System.out.println("Paso 1: " + miSetup.getDescripcion());
        System.out.println("Costo: $" + miSetup.getPrecio() + "\n");

        miSetup = new ProcesadorDecorator(miSetup);
        System.out.println("Paso 2: " + miSetup.getDescripcion());
        System.out.println("Costo: $" + miSetup.getPrecio() + "\n");

        miSetup = new RAMDecorator(miSetup);
        System.out.println("Paso 3: " + miSetup.getDescripcion());
        System.out.println("Costo: $" + miSetup.getPrecio() + "\n");
        
        miSetup = new CoolerDecorator(miSetup);
        System.out.println("Setup Final: " + miSetup.getDescripcion());
        System.out.println("Costo TOTAL: $" + miSetup.getPrecio());
    }
}
