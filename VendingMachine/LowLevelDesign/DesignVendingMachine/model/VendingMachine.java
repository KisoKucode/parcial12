package LowLevelDesign.DesignVendingMachine.model;

import LowLevelDesign.DesignVendingMachine.model.VendingStates.State;
import LowLevelDesign.DesignVendingMachine.model.VendingStates.impl.IdleState;
import LowLevelDesign.DesignVendingMachine.model.payment.CalculadoraValorMonedas;
import LowLevelDesign.DesignVendingMachine.model.payment.CalculadoraValorMonedasPorDefecto;
import LowLevelDesign.DesignVendingMachine.view.VendingMachineView;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class VendingMachine {

    private State vendingMachineState;
    private Inventory inventory;
    private List<Coin> coinList;
    private final VendingMachineView view;
    private final CalculadoraValorMonedas calculadoraValorMonedas;
    private final Ventas ventas;

    public VendingMachine(VendingMachineView view) {
        this(view, new CalculadoraValorMonedasPorDefecto(), new Ventas());
    }

    public VendingMachine(
            VendingMachineView view,
            CalculadoraValorMonedas calculadoraValorMonedas,
            Ventas ventas) {
        this.view = Objects.requireNonNull(view);
        this.calculadoraValorMonedas = Objects.requireNonNull(calculadoraValorMonedas);
        this.ventas = Objects.requireNonNull(ventas);
        this.vendingMachineState = new IdleState();
        this.inventory = new Inventory(10);
        this.coinList = new ArrayList<>();
    }

    public VendingMachineView getView() {
        return view;
    }

    public CalculadoraValorMonedas getCalculadoraValorMonedas() {
        return calculadoraValorMonedas;
    }

    public Ventas getVentas() {
        return ventas;
    }

    public State getVendingMachineState() {
        return vendingMachineState;
    }

    public void setVendingMachineState(State vendingMachineState) {
        this.vendingMachineState = vendingMachineState;
    }

    public Inventory getInventory() {
        return inventory;
    }

    public void setInventory(Inventory inventory) {
        this.inventory = inventory;
    }

    public List<Coin> getCoinList() {
        return coinList;
    }

    public void setCoinList(List<Coin> coinList) {
        this.coinList = coinList;
    }
}
