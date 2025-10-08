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

public class InscripcionModel {
    private List<Curso> cursosInscritos;
    private double costoTotal;

    public InscripcionModel() {
        this.cursosInscritos = new ArrayList<>();
        this.costoTotal = 0.0;
    }

    public void agregarCurso(Curso curso) {
        this.cursosInscritos.add(curso);
        recalcularTotal();
    }

    public void eliminarCurso(Curso curso) {
        this.cursosInscritos.remove(curso);
        recalcularTotal();
    }
    
 
    private void recalcularTotal() {
        this.costoTotal = cursosInscritos.stream()
                                         .mapToDouble(Curso::getCosto)
                                         .sum();
    }

    // Getters
    public List<Curso> getCursosInscritos() {
        return new ArrayList<>(cursosInscritos); 
    }
    
    public double getCostoTotal() {
        return costoTotal;
    }
}