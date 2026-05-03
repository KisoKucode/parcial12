package LowLevelDesign.DesignVendingMachine;

import LowLevelDesign.DesignVendingMachine.controller.VendingMachineController;
import LowLevelDesign.DesignVendingMachine.model.VendingMachine;
import LowLevelDesign.DesignVendingMachine.view.ConsoleVendingMachineView;

public class Main {

    public static void main(String[] args) {

        ConsoleVendingMachineView vista = new ConsoleVendingMachineView();
        VendingMachine modelo = new VendingMachine(vista);
        VendingMachineController controlador = new VendingMachineController(modelo, vista);

        try {
            controlador.ejecutarEscenarioDemo();
        } catch (Exception e) {
            controlador.mostrarInventarioEnVista();
        }
    }
}
