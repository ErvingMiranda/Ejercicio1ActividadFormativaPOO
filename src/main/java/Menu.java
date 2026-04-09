import Services.RegistroEstudiantes;
import Models.Estudiante;
import Models.Carrera;
import java.util.Scanner;

public class Menu {
    private Scanner scanner;
    private RegistroEstudiantes registro;

    public Menu() {
        scanner = new Scanner(System.in);
        registro = new RegistroEstudiantes();
    }

    public void iniciar() {
        int opcion;

        do {
            limpiarConsola();
            mostrarOpciones();
            opcion = leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1:
                    registrarEstudiante();
                    pausar();
                    break;
                case 2:
                    mostrarEstudiantes();
                    pausar();
                    break;
                case 3:
                    mostrarResumen();
                    pausar();
                    break;
                case 4:
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opción inválida.");
                    pausar();
            }

        } while (opcion != 4);
    }

    private void pausar() {
        System.out.print("\nPresiona ENTER para continuar...");
        scanner.nextLine();
    }

    private void limpiarConsola() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    private void mostrarOpciones() {
        System.out.println("\nMenú");
        System.out.println("1. Registrar estudiante");
        System.out.println("2. Mostrar estudiantes");
        System.out.println("3. Mostrar cantidad de aprobados y reprobados");
        System.out.println("4. Salir");
    }

    private void registrarEstudiante() {
        System.out.println("\n Registro de estudiante ");

        System.out.print("Código: ");
        String codigo = scanner.nextLine();

        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();

        System.out.print("Nombre de la carrera: ");
        String nombreCarrera = scanner.nextLine();

        int duracion = leerEntero("Duración de la carrera en años: ");
        double promedio = leerPromedioValido();

        Carrera carrera = new Carrera(nombreCarrera, duracion);
        Estudiante estudiante = new Estudiante(codigo, nombre, carrera, promedio);

        registro.agregarEstudiante(estudiante);
        System.out.println("Estudiante registrado correctamente.");
    }

    private void mostrarEstudiantes() {
        System.out.println("\n Lista de estudiantes:");

        if (registro.estaVacio()) {
            System.out.println("No hay estudiantes registrados.");
            return;
        }

        for (Estudiante e : registro.getEstudiantes()) {
            System.out.println("----------------------------");
            System.out.println(e);
        }
    }

    private void mostrarResumen() {
        System.out.println("\nResumen de estudiantes:");
        System.out.println("Cantidad de aprobados: " + registro.contarAprobados());
        System.out.println("Cantidad de reprobados: " + registro.contarReprobados());
    }

    private int leerEntero(String mensaje) {
        int valor;
        while (true) {
            try {
                System.out.print(mensaje);
                valor = Integer.parseInt(scanner.nextLine());
                return valor;
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Debe ingresar un número entero.");
            }
        }
    }

    private double leerPromedioValido() {
        double promedio;

        while (true) {
            try {
                System.out.print("Promedio (0 - 100): ");
                promedio = Double.parseDouble(scanner.nextLine());

                if (promedio < 0 || promedio > 100) {
                    System.out.println("El promedio debe estar entre 0 y 100.");
                }
                else {
                    return promedio;
                }

            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Debe ser un número.");
            }
        }
    }
}
