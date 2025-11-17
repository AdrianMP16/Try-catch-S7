public abstract class Producto {
    private String codigo;
    private String nombre;
    private double precioBase;

    public Producto(String codigo, String nombre, double precioBase) {
        if (codigo == null || codigo.trim().isEmpty())
            throw new IllegalArgumentException("Código no puede estar vacío.");
        if (nombre == null || nombre.trim().isEmpty())
            throw new IllegalArgumentException("Nombre no puede estar vacío.");
        if (precioBase < 0)
            throw new IllegalArgumentException("Precio base no puede ser negativo.");

        this.codigo = codigo.trim();
        this.nombre = nombre.trim();
        this.precioBase = precioBase;
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public double getPrecioBase() { return precioBase; }

    public abstract double getPrecioFinal();

    @Override
    public String toString() {
        return String.format("Código: %s, Nombre: %s, Precio base: %.2f, Precio final: %.2f",
                codigo, nombre, precioBase, getPrecioFinal());
    }
}

