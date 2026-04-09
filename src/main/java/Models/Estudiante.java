package Models;
import Services.IEvaluable;

public class Estudiante implements IEvaluable {
    private String codigo;
    private String nombre;
    private Carrera carrera;
    private double promedio;

    public Estudiante(String codigo, String nombre, Carrera carrera, double promedio) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.carrera = carrera;
        this.promedio = promedio;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public Carrera getCarrera() {
        return carrera;
    }

    public double getPromedio() {
        return promedio;
    }

    @Override
    public boolean aprobo() {
        return promedio >= 70;
    }

    @Override
    public String toString() {
        return "Código: " + codigo +
                "\nNombre: " + nombre +
                "\nCarrera: " + carrera.getNombre() +
                "\nPromedio: " + promedio +
                "\nEstado: " + (aprobo() ? "Aprobado" : "Reprobado");
    }
}