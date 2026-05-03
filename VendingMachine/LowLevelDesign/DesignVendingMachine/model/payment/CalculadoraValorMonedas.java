package LowLevelDesign.DesignVendingMachine.model.payment;

import LowLevelDesign.DesignVendingMachine.model.Coin;

import java.util.List;

public interface CalculadoraValorMonedas {

    int totalCentavos(List<Coin> monedas);
}
