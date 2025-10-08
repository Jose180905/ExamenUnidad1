/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Main;

import Controlador.inscripcionController;
import Modelo.InscripcionModel;
import Vista.InscripcionVista;

/**
 *
 * @author josem
 */
public class MainApp {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        System.out.println("Iniciando Modulo de Inscripcion...");
        
InscripcionModel model = new InscripcionModel();
        

        InscripcionVista view = new InscripcionVista(null); 
        

        inscripcionController controller = new inscripcionController(model, view);
        

        view.setControlador(controller); 
        
    
        controller.iniciarAplicacion(); 
    }
    }
    

