/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio02;

/**
 *
 * @author gonza
 */
public class Principal {
    
  public static void main(String[] args) {
           
        Mascota mascota = new Mascota("Tobi", "Perro", 13);
        mascota.mostrarInfo();

        System.out.println("\nCumpliendo años: ");
        mascota.cumplirAnios();
        mascota.mostrarInfo();
}
}
