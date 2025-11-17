public class PruebaEstudiante {
    public static void main(String[] args) {
        try {
            Estudiante e = new Estudiante("", 25);
        } catch (IllegalArgumentException ex) {
            System.out.println("Error: " + ex.getMessage());
        }

        try {
            Estudiante e2 = new Estudiante("Ana", 200);
        } catch (IllegalArgumentException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }
}

