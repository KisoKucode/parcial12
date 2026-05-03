package LowLevelDesign.DesignVendingMachine.model.payment;

import LowLevelDesign.DesignVendingMachine.model.Coin;

import java.util.List;

public class CalculadoraValorMonedasPorDefecto implements CalculadoraValorMonedas {

    @Override
    public int totalCentavos(List<Coin> monedas) {
        int total = 0;
        for (Coin coin : monedas) {
            total += coin.value;
        }
        return total;
    }
}
