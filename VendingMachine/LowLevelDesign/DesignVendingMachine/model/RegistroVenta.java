package LowLevelDesign.DesignVendingMachine.model;

public final class RegistroVenta {

    private final int codigoProducto;
    private final ItemType tipo;
    private final int precioCentavos;

    public RegistroVenta(int codigoProducto, ItemType tipo, int precioCentavos) {
        if (tipo == null) {
            throw new IllegalArgumentException("tipo");
        }
        this.codigoProducto = codigoProducto;
        this.tipo = tipo;
        this.precioCentavos = precioCentavos;
    }

    public int getCodigoProducto() {
        return codigoProducto;
    }

    public ItemType getTipo() {
        return tipo;
    }

    public int getPrecioCentavos() {
        return precioCentavos;
    }
}
