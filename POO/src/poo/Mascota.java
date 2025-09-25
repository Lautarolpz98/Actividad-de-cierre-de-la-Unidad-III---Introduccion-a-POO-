/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poo;

/**
 *
 * @author lauta
 */
public class Mascota {
    String nombre;
    String especie;
    int edad;
   
   //metodos
      void mostrarInfo() {
       System.out.println(nombre + " " + especie + "  " + edad);
    }

    // Sumar años: solo valores positivos
    void cumpliAnios(int anios) {
       
        edad =+ anios;
    
   }
}