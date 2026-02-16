public class Main {
    public static void main(String[] args) {

        System.out.println("Programa iniciado correctamente");

        Estudiante estudiante1 = new Estudiante("Juan Pérez", 20, "A123");
        Estudiante estudiante2 = new Estudiante("María López", 17, "B456");

        System.out.println("Información del estudiante 1:");
        estudiante1.mostrarInformacion();

        System.out.println("\nInformación del estudiante 2:");
        estudiante2.mostrarInformacion();
    }
}
