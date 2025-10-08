/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;

import Controlador.inscripcionController;
import Modelo.Curso;
import Modelo.InscripcionModel;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author josem
 */
public class InscripcionVista {
    private inscripcionController controlador;

   
    public InscripcionVista(inscripcionController controlador) {
        this.controlador = controlador;
    }


    public void mostrarInterfazInicial(List<Curso> disponibles, InscripcionModel inscripcion) {
        System.out.println("====== INSCRIPCION DE CLASES ======");
        mostrarCursosDisponibles(disponibles);
        mostrarCursosInscritos(inscripcion);
        
      
        Scanner scanner = new Scanner(System.in);
        System.out.println("\nIngrese el ID del curso a inscribir (o 'FIN' para confirmar):");
        String input = scanner.nextLine();
        
        if (!input.equalsIgnoreCase("FIN")) {
   
            controlador.notificarSeleccionCurso(input);
        } else {

            controlador.confirmarInscripcion();
        }
    }
    

    public void mostrarCursosDisponibles(List<Curso> cursos) {
        System.out.println("\n--- CLASES DISPONIBLES ---");
        if (cursos.isEmpty()) {
            System.out.println("[NO HAY CURSOS DISPONIBLES]");
            return;
        }
        cursos.forEach(c -> System.out.println("  [" + c.getId() + "] " + c.getNombre() + " | $" + c.getCosto()));
    }
    

    public void mostrarCursosInscritos(InscripcionModel inscripcion) {
        System.out.println("\n--- CLASES INSCRITAS ---");
        if (inscripcion.getCursosInscritos().isEmpty()) {
            System.out.println("[Ninguno]");
        } else {
            inscripcion.getCursosInscritos().forEach(c -> System.out.println("  - " + c.getNombre()));
        }
        System.out.printf("MONTO TOTAL A PAGAR: $%.2f\n", inscripcion.getCostoTotal());
    }

    public void mostrarFichaDePago(List<Curso> cursos, double total) {
        System.out.println("\n==================================");
        System.out.println("       FICHA DE PAGO GENERADA      ");
        System.out.println("==================================");
        System.out.println("CURSOS INSCRITOS:");
        cursos.forEach(c -> System.out.printf("  - %s: $%.2f\n", c.getNombre(), c.getCosto()));
        System.out.println("----------------------------------");
        System.out.printf("COSTO TOTAL: $%.2f\n", total);
        System.out.println("==================================");
    }
    
    public void mostrarError(String mensaje) {
        System.err.println("ERROR: " + mensaje);
    }
    
    public void setControlador(Controlador.inscripcionController controlador) {
    this.controlador = controlador;
}

}
