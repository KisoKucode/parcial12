package LowLevelDesign.DesignVendingMachine.controller;

import LowLevelDesign.DesignVendingMachine.model.Item;
import LowLevelDesign.DesignVendingMachine.model.ItemShelf;
import LowLevelDesign.DesignVendingMachine.model.ItemType;
import LowLevelDesign.DesignVendingMachine.model.VendingMachine;
import LowLevelDesign.DesignVendingMachine.model.VendingStates.State;
import LowLevelDesign.DesignVendingMachine.model.Coin;
import LowLevelDesign.DesignVendingMachine.view.VendingMachineView;

public class VendingMachineController {

    private final VendingMachine modelo;
    private final VendingMachineView vista;

    public VendingMachineController(VendingMachine modelo, VendingMachineView vista) {
        this.modelo = modelo;
        this.vista = vista;
    }

    public VendingMachine getModelo() {
        return modelo;
    }

    public void rellenarInventarioPredeterminado() {
        ItemShelf[] slots = modelo.getInventory().getInventory();
        for (int i = 0; i < slots.length; i++) {
            Item newItem = new Item();
            if (i >= 0 && i < 3) {
                newItem.setType(ItemType.COKE);
                newItem.setPrice(12);
            } else if (i >= 3 && i < 5) {
                newItem.setType(ItemType.PEPSI);
                newItem.setPrice(9);
            } else if (i >= 5 && i < 7) {
                newItem.setType(ItemType.JUICE);
                newItem.setPrice(13);
            } else if (i >= 7 && i < 10) {
                newItem.setType(ItemType.SODA);
                newItem.setPrice(7);
            }
            slots[i].setItem(newItem);
            slots[i].setSoldOut(false);
        }
    }

    public void mostrarInventarioEnVista() {
        ItemShelf[] slots = modelo.getInventory().getInventory();
        for (ItemShelf shelf : slots) {
            vista.mostrarMensaje(
                    "CodeNumber: "
                            + shelf.getCode()
                            + " Item: "
                            + shelf.getItem().getType().name()
                            + " Price: "
                            + shelf.getItem().getPrice()
                            + " isAvailable: "
                            + !shelf.isSoldOut());
        }
    }

    public void ejecutarEscenarioDemo() throws Exception {
        vista.mostrarMensaje("Currently Vending machine is in IdleState");
        vista.mostrarMensaje("|");
        vista.mostrarMensaje("filling up the inventory");
        vista.mostrarMensaje("|");

        rellenarInventarioPredeterminado();
        mostrarInventarioEnVista();

        vista.mostrarMensaje("|");
        vista.mostrarMensaje("clicking on InsertCoinButton");
        vista.mostrarMensaje("|");

        State vendingState = modelo.getVendingMachineState();
        vendingState.clickOnInsertCoinButton(modelo);

        vendingState = modelo.getVendingMachineState();
        vendingState.insertCoin(modelo, Coin.NICKEL);
        vendingState.insertCoin(modelo, Coin.QUARTER);

        vista.mostrarMensaje("|");
        vista.mostrarMensaje("clicking on ProductSelectionButton");
        vista.mostrarMensaje("|");

        vendingState = modelo.getVendingMachineState();
        vendingState.clickOnStartProductSelectionButton(modelo);

        vendingState = modelo.getVendingMachineState();
        vendingState.chooseProduct(modelo, 102);

        mostrarInventarioEnVista();
    }
}
