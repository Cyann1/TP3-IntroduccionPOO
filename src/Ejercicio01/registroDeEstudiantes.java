package Ejercicio01;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


/**
 *
 * @author gonza
 */
public class registroDeEstudiantes {
    
    public static void main(String[] args) {
        
        Estudiante est = new Estudiante("Gonzalo", "Luna", "Programacion II", 6);
        est.mostrarInfo();
        
         System.out.println("\nSubiendo calificación...");
        est.subirCalificacion(2.0);
        est.mostrarInfo();

        System.out.println("\nBajando calificación...");
        est.bajarCalificacion(0.5);
        est.mostrarInfo();
        
    }
    
}
