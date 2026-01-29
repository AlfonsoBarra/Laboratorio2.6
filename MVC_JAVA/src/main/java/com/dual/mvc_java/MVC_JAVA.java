package com.dual.mvc_java;

import controlador.ControladorAlumno;
import dao.AlumnoDao;
import vista.VistaAlumno;

public class MVC_JAVA {

    public static void main(String[] args) {
        
        VistaAlumno vista = new VistaAlumno();
        
        
        AlumnoDao dao = new AlumnoDao();
        
        
        new ControladorAlumno(vista, dao);
        
        
        vista.setTitle("Proyecto MVC Modelo Dual");
        vista.setVisible(true);
        vista.setLocationRelativeTo(null); 
    }
}