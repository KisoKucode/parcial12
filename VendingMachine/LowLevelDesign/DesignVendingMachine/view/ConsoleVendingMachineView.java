package LowLevelDesign.DesignVendingMachine.view;

public class ConsoleVendingMachineView implements VendingMachineView {

    @Override
    public void mostrarMensaje(String texto) {
        System.out.println(texto);
    }
}
