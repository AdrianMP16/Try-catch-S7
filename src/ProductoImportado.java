public class ProductoImportado extends Producto {
    private static final double IMPUESTO_IMPORTACION = 0.05;

    public ProductoImportado(String codigo, String nombre, double precioBase) {
        super(codigo, nombre, precioBase);
    }

    @Override
    public double getPrecioFinal() {
        return getPrecioBase() * (1 + IMPUESTO_IMPORTACION);
    }
}
