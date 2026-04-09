package Services;
import Models.Estudiante;
import java.util.ArrayList;
import java.util.List;

public class RegistroEstudiantes {
    private List<Estudiante> estudiantes;

    public RegistroEstudiantes() {
        estudiantes = new ArrayList<>();
    }

    public void agregarEstudiante(Estudiante estudiante) {
        estudiantes.add(estudiante);
    }

    public List<Estudiante> getEstudiantes() {
        return estudiantes;
    }

    public int contarAprobados() {
        int contador = 0;
        for (Estudiante e : estudiantes) {
            if (e.aprobo()) {
                contador++;
            }
        }
        return contador;
    }

    public int contarReprobados() {
        int contador = 0;
        for (Estudiante e : estudiantes) {
            if (!e.aprobo()) {
                contador++;
            }
        }
        return contador;
    }

    public boolean estaVacio() {
        return estudiantes.isEmpty();
    }
}