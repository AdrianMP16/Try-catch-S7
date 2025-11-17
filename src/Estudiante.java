public class Estudiante {
    private String nombre;
    private int edad;

    public Estudiante(String nombre, int edad) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("Nombre no puede estar vacío.");
        }
        if (edad < 0 || edad > 120) {
            throw new IllegalArgumentException("Edad inválida. Debe estar entre 0 y 120.");
        }
        this.nombre = nombre.trim();
        this.edad = edad;
    }

    // getters
    public String getNombre() { return nombre; }
    public int getEdad() { return edad; }
}

