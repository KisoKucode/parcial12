package LowLevelDesign.DesignVendingMachine.model;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.concurrent.atomic.AtomicInteger;

class VentasTest {

    @Test
    void registrarVenta_incrementaContador() {
        Ventas ventas = new Ventas();

        Assertions.assertEquals(0, ventas.contarVentas());
        ventas.registrarVenta(new RegistroVenta(101, ItemType.COKE, 10));
        ventas.registrarVenta(new RegistroVenta(102, ItemType.PEPSI, 15));
        Assertions.assertEquals(2, ventas.contarVentas());
    }

    @Test
    void obtenerTotalIngresosCentavos_sumaPreciosRegistrados() {
        Ventas ventas = new Ventas();
        ventas.registrarVenta(new RegistroVenta(101, ItemType.SODA, 7));
        ventas.registrarVenta(new RegistroVenta(105, ItemType.JUICE, 13));
        Assertions.assertEquals(20, ventas.obtenerTotalIngresosCentavos());
    }

    @Test
    void agregarOyente_seNotificaCadaRegistro_sinModificarVentas() {
        Ventas ventas = new Ventas();
        AtomicInteger invocaciones = new AtomicInteger(0);
        ventas.agregarOyente(registro -> invocaciones.incrementAndGet());

        ventas.registrarVenta(new RegistroVenta(103, ItemType.COKE, 12));

        Assertions.assertEquals(1, invocaciones.get());
        Assertions.assertEquals(12, ventas.obtenerTotalIngresosCentavos());
    }
}
