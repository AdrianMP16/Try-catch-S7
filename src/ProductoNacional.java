public class ProductoNacional extends Producto {
    private static final double IVA = 0.12;

    public ProductoNacional(String codigo, String nombre, double precioBase) {
        super(codigo, nombre, precioBase);
    }

    @Override
    public double getPrecioFinal() {
        return getPrecioBase() * (1 + IVA);
    }
}

