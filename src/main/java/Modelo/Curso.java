/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author josem
 */
public class Curso {
    private String id;
    private String nombre;
    private double costo;

    public Curso(String id, String nombre, double costo) {
        this.id = id;
        this.nombre = nombre;
        this.costo = costo;
    }

    // Getters y Setters
    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public double getCosto() { return costo; }

    // Método útil para mostrar en la Ficha de Pago
    @Override
    public String toString() {
        return nombre + " - $" + costo;
    }
}
