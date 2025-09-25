/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poo;

/**
 *
 * @author lauta
 */
public class Gallina {
    private int idGallina;
    private int edad;           
    private int huevosPuestos; 
    
    
    
     // Métodos
    
   
    public void ponerHuevo() {
        huevosPuestos++;
        System.out.println("Gallina " + idGallina + " ha puesto un huevo. Total ahora: " + huevosPuestos);
    }

    public void envejecer() {
        edad++;
        System.out.println("Gallina " + idGallina + " ha envejecido. Edad actual: " + edad);
    }

    public void mostrarEstado() {
        System.out.println("Gallina " + idGallina + " | Edad: " + edad + " | Huevos puestos: " + huevosPuestos);
    }

    
    //getter setter 
      public int getIdGallina() {
        return idGallina;
    }

    public void setIdGallina(int nidGallina) {
        idGallina = nidGallina;
    }
   
}
