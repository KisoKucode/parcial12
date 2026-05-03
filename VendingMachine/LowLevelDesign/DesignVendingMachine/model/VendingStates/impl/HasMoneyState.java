package LowLevelDesign.DesignVendingMachine.model.VendingStates.impl;

import LowLevelDesign.DesignVendingMachine.model.Coin;
import LowLevelDesign.DesignVendingMachine.model.Item;
import LowLevelDesign.DesignVendingMachine.model.VendingMachine;
import LowLevelDesign.DesignVendingMachine.model.VendingStates.State;

import java.util.List;

public class HasMoneyState implements State {

    @Override
    public void clickOnInsertCoinButton(VendingMachine machine) {
    }

    @Override
    public void clickOnStartProductSelectionButton(VendingMachine machine) throws Exception {
        machine.setVendingMachineState(new SelectionState());
        machine.getView().mostrarMensaje("Currently Vending machine is in SelectionState");
    }

    @Override
    public void insertCoin(VendingMachine machine, Coin coin) throws Exception {
        machine.getView().mostrarMensaje("Accepted the coin");
        machine.getCoinList().add(coin);
    }

    @Override
    public void chooseProduct(VendingMachine machine, int codeNumber) throws Exception {
        throw new Exception("you need to click on start product selection button first");
    }

    @Override
    public int getChange(int returnChangeMoney) throws Exception {
        throw new Exception("you can not get change in hasMoney state");
    }

    @Override
    public Item dispenseProduct(VendingMachine machine, int codeNumber) throws Exception {
        throw new Exception("product can not be dispensed in hasMoney state");
    }

    @Override
    public List<Coin> refundFullMoney(VendingMachine machine) throws Exception {
        machine.getView().mostrarMensaje("Returned the full amount back in the Coin Dispense Tray");
        machine.setVendingMachineState(new IdleState(machine));
        return machine.getCoinList();
    }

    @Override
    public void updateInventory(VendingMachine machine, Item item, int codeNumber) throws Exception {
        throw new Exception("you can not update inventory in hasMoney  state");
    }
}
