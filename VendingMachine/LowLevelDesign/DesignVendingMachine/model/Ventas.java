package LowLevelDesign.DesignVendingMachine.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Ventas {

    private final List<RegistroVenta> historial = new ArrayList<>();
    private final List<VentaOyente> oyentes = new ArrayList<>();

    public void agregarOyente(VentaOyente oyente) {
        oyentes.add(Objects.requireNonNull(oyente, "oyente"));
    }

    public void registrarVenta(RegistroVenta registro) {
        Objects.requireNonNull(registro, "registro");
        historial.add(registro);
        for (VentaOyente oyente : oyentes) {
            oyente.onRegistroVenta(registro);
        }
    }

    public int obtenerTotalIngresosCentavos() {
        return historial.stream().mapToInt(RegistroVenta::getPrecioCentavos).sum();
    }

    public int contarVentas() {
        return historial.size();
    }
}
