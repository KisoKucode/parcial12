package LowLevelDesign.DesignVendingMachine.model.VendingStates.impl;

import LowLevelDesign.DesignVendingMachine.model.Coin;
import LowLevelDesign.DesignVendingMachine.model.Item;
import LowLevelDesign.DesignVendingMachine.model.VendingMachine;
import LowLevelDesign.DesignVendingMachine.model.VendingStates.State;

import java.util.List;

public class SelectionState implements State {

    @Override
    public void clickOnInsertCoinButton(VendingMachine machine) throws Exception {
        throw new Exception("you can not click on insert coin button in Selection state");
    }

    @Override
    public void clickOnStartProductSelectionButton(VendingMachine machine) {
    }

    @Override
    public void insertCoin(VendingMachine machine, Coin coin) throws Exception {
        throw new Exception("you can not insert Coin in selection state");
    }

    @Override
    public void chooseProduct(VendingMachine machine, int codeNumber) throws Exception {

        Item item = machine.getInventory().getItem(codeNumber);

        int paidByUser = machine.getCalculadoraValorMonedas().totalCentavos(machine.getCoinList());

        if (paidByUser < item.getPrice()) {
            machine.getView().mostrarMensaje(
                    "Insufficient Amount, Product you selected is for price: "
                            + item.getPrice()
                            + " and you paid: "
                            + paidByUser);
            refundFullMoney(machine);
            throw new Exception("insufficient amount");
        }
        if (paidByUser > item.getPrice()) {
            int cambio = paidByUser - item.getPrice();
            machine.getView()
                    .mostrarMensaje("Returned the change in the Coin Dispense Tray: " + cambio);
        }
        machine.setVendingMachineState(new DispenseState(machine, codeNumber));
    }

    @Override
    public int getChange(int returnExtraMoney) throws Exception {
        return returnExtraMoney;
    }

    @Override
    public List<Coin> refundFullMoney(VendingMachine machine) throws Exception {
        machine.getView().mostrarMensaje("Returned the full amount back in the Coin Dispense Tray");
        machine.setVendingMachineState(new IdleState(machine));
        return machine.getCoinList();
    }

    @Override
    public Item dispenseProduct(VendingMachine machine, int codeNumber) throws Exception {
        throw new Exception("product can not be dispensed Selection state");
    }

    @Override
    public void updateInventory(VendingMachine machine, Item item, int codeNumber) throws Exception {
        throw new Exception("Inventory can not be updated in Selection state");
    }
}
