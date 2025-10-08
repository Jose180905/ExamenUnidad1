/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author josem
 */
public class CursosData {

    private static List<Curso> listaCursos;

    public static List<Curso> getCursosDisponibles() {
        if (listaCursos == null) {
            listaCursos = new ArrayList<>();

            listaCursos.add(new Curso("P301", "Programacion I", 500.00));
            listaCursos.add(new Curso("M202", "Matematicas", 500.00));
            listaCursos.add(new Curso("A101", "Algebra", 500.00));
            listaCursos.add(new Curso("I105", "Ingles A2", 500.00));
            listaCursos.add(new Curso("B402", "Base de datos", 500.00));
        }
        return listaCursos;
    }

    public static Curso obtenerCursoPorId(String id) {
        return listaCursos.stream()
                .filter(c -> c.getId().equalsIgnoreCase(id))
                .findFirst()
                .orElse(null);
    }
    
    public static void eliminarCursoDisponible(Curso curso) {
        listaCursos.remove(curso);
    }
}
