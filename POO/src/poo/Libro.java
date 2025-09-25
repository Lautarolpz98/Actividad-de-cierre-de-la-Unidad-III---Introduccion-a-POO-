/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poo;

/**
 *
 * @author lauta
 */
public class Libro {
     private String titulo;
    private String autor;
    private int anioPublicacion;
    
     //metodos
     
     void mostrarDatos(){
         System.out.println(titulo + " " + autor + " " +anioPublicacion);
     }

    
    //getters
    public String getTitulo(){
        return titulo = "Do Androids Dream of Electric Sheep?";
    }
     public String getAutor(){
        return autor = "Philip K. Dick";
    }
     public int getAnioPublicacion(){
        return anioPublicacion;
    }
     
     //setters
     public void setAnioPublicacion(int nAñoPublicacion){
         if(nAñoPublicacion != 0)
         {
             anioPublicacion = nAñoPublicacion;
         }
   }
}
