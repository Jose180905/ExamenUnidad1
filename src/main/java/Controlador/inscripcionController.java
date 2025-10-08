/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Modelo.Curso;
import Modelo.CursosData;
import Modelo.InscripcionModel;
import Vista.InscripcionVista;

/**
 *
 * @author josem
 */
public class inscripcionController {
     private InscripcionModel model;
    private InscripcionVista view;

    public inscripcionController(InscripcionModel model, InscripcionVista view) {
        this.model = model;
        this.view = view;
    }
    

    public void notificarSeleccionCurso(String idCurso) {
        Curso curso = CursosData.obtenerCursoPorId(idCurso);
        
        if (curso != null) {
 
            CursosData.eliminarCursoDisponible(curso);
            model.agregarCurso(curso); 
        } else {
            view.mostrarError("Curso con ID " + idCurso + " no encontrado o ya inscrito.");
        }
        

        view.mostrarCursosDisponibles(CursosData.getCursosDisponibles());
        view.mostrarCursosInscritos(model);
        

        view.mostrarInterfazInicial(CursosData.getCursosDisponibles(), model);
    }


    public void confirmarInscripcion() {
        if (model.getCursosInscritos().isEmpty()) {
            view.mostrarError("No se ha inscrito a ningún curso. Cancelando operación.");
            return;
        }
        
  
        view.mostrarFichaDePago(model.getCursosInscritos(), model.getCostoTotal());
    }
    
    public void iniciarAplicacion() {
    view.mostrarInterfazInicial(CursosData.getCursosDisponibles(), model);
}
}
