
package poo;

import java.util.Scanner;



public class POO {


public static void main(String[] args) {

    Estudiante alumno = new Estudiante();
    alumno.apellido = "Lopez";
    alumno.nombre = "Lautaro";
    alumno.curso = "TUPD";
    alumno.calificacion = 0;
    alumno.mostrarInfo();
    alumno.subirCalificacion(100);
    alumno.mostrarInfo();
    alumno.bajarCalificacion(20);
    alumno.mostrarInfo();
    System.out.println("--------------------------------------------------------");




   //2.Registro Mascota
    Mascota perro = new Mascota();
    perro.nombre = "Emilio";
    perro.especie = "Callejero";
    perro.edad = 0;
    perro.mostrarInfo();
    perro.cumpliAnios(3);
    perro.mostrarInfo();
    perro.cumpliAnios(7);
    perro.mostrarInfo();
    perro.cumpliAnios(10);
    perro.mostrarInfo();
//3.Encapsulamiento con la Clase Libro
    System.out.println("--------------------------------------------------------");

    Libro l1 = new Libro();
    l1.getTitulo();
    l1.getAutor();
    l1.getAnioPublicacion();
    l1.mostrarDatos();
    l1.setAnioPublicacion(1900);
    l1.mostrarDatos();
    l1.setAnioPublicacion(1968);
    l1.mostrarDatos();
    l1.setAnioPublicacion(0);
    l1.mostrarDatos();
    System.out.println("--------------------------------------------------------");

//4. Gestión de Gallinas en Granja Digital
   Gallina g1 = new Gallina();
   g1.mostrarEstado();
   g1.setIdGallina(901);
   g1.envejecer();
   g1.envejecer();
   g1.mostrarEstado();
   g1.ponerHuevo();
   g1.envejecer();
   g1.ponerHuevo();
   g1.mostrarEstado();

    Gallina g2 = new Gallina();
   g2.mostrarEstado();
   g2.setIdGallina(102);
   g2.mostrarEstado();
   g2.envejecer();
   g2.envejecer();
   g2.ponerHuevo();
   g2.ponerHuevo();
   g2.ponerHuevo();
   g2.ponerHuevo();
   g2.mostrarEstado();
   System.out.println("--------------------------------------------------------");
//5. Simulación de Nave Espacial
   NaveEspacial prometeo = new NaveEspacial();
   prometeo.setnombre("Prometeo");
   prometeo.despegar();
   prometeo.avanzar(10);
   prometeo.mostrarEstado();
   prometeo.recargarCombustible(100);
   prometeo.despegar();
   prometeo.avanzar(10);
    prometeo.avanzar(10); 
    prometeo.avanzar(10);
    prometeo.mostrarEstado();
    prometeo.avanzar(70);
   prometeo.mostrarEstado();
   
   
   




}

}
