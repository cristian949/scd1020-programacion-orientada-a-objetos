/*
 * Proyecto final de Programación Orientada a Objetos.
 *
 * Este programa modela una pequeña universidad con clases para
 * estudiantes y cursos.  Un curso puede matricular a varios
 * estudiantes, calcular su calificación promedio y mostrar la lista de
 * participantes.  Las clases utilizan encapsulamiento, constructores,
 * métodos de acceso (getters/setters) y colecciones de Java.
 */

import java.util.ArrayList;
import java.util.List;

class Student {
    private String nombre;
    private double calificacion;

    public Student(String nombre, double calificacion) {
        this.nombre = nombre;
        this.calificacion = calificacion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getCalificacion() {
        return calificacion;
    }

    public void setCalificacion(double calificacion) {
        this.calificacion = calificacion;
    }

    @Override
    public String toString() {
        return nombre + " (" + calificacion + ")";
    }
}

class Course {
    private String nombre;
    private List<Student> estudiantes;

    public Course(String nombre) {
        this.nombre = nombre;
        this.estudiantes = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void addStudent(Student estudiante) {
        estudiantes.add(estudiante);
    }

    public double calcularPromedio() {
        if (estudiantes.isEmpty()) {
            return 0.0;
        }
        double suma = 0.0;
        for (Student e : estudiantes) {
            suma += e.getCalificacion();
        }
        return suma / estudiantes.size();
    }

    public void imprimirLista() {
        System.out.println("Curso: " + nombre);
        for (Student e : estudiantes) {
            System.out.println(" - " + e);
        }
        System.out.printf("Promedio del curso: %.2f\n", calcularPromedio());
    }
}

public class University {
    public static void main(String[] args) {
        Course programacion = new Course("Programacion");
        programacion.addStudent(new Student("Estudiante A", 9.5));
        programacion.addStudent(new Student("Estudiante B", 8.7));
        programacion.addStudent(new Student("Estudiante C", 10.0));
        programacion.imprimirLista();
    }
}