
package poo;

/**
 *
 * @author lauta
 */
public class Estudiante {
    //atributos
    String nombre;
    String apellido; 
    String curso;
    int calificacion;
   
    
     // Método para comprobar calificación
    private void comprobar() {
        if (calificacion < 0) {
            System.out.println("No puedes tener calificacion negativa. Se ajusto a 0.");
            calificacion = 0;
        }
        else if (calificacion > 100) {
            System.out.println("La calificacion no puede superar los 100 puntos.se ajusto a 100.");
            calificacion = 0;
        }
    }
    //METODOS
     void mostrarInfo(){
      System.out.println(apellido+" "+nombre+" "+curso+" "+calificacion); 
    }
    
   void subirCalificacion(int puntos){
       if(puntos > 0){
    calificacion += puntos;
    comprobar();
       }
       else{
           System.out.println("Debe ser un valor mayor a 0");
       }
   }
   void bajarCalificacion(int puntos){
        if(puntos > 0){      
    calificacion -= puntos;
    comprobar();
       }
      else{
           System.out.println("Debe ser un valor mayor a 0");
      }
   }
    }
