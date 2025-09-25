/*
* Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
* Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
*/
package poo;

/**
*
* @author lauta
*/
public class NaveEspacial {
private String nombre;
private int combustible;
private int recorrido;
void mostrarEstado(){
System.out.println("La nave espacial " + nombre + 
" tiene " + combustible + " de combustible y avanzo " + 
recorrido + " Kms");
}

void setnombre(String nNombre){
nombre = nNombre;
}



//metodos
void despegar(){
if(combustible > 0){
combustible -= 5; // al despegar consume algo de combustible
System.out.println("La nave " + nombre + " esta despegando...");
} else {
System.out.println("La nave no tiene combustible para despegar.");
}
}

void recargarCombustible(int cantidad){
if(cantidad > 0){
combustible += cantidad; // sumamos en lugar de sobrescribir
System.out.println("Se recargaron " + cantidad + " unidades de combustible.");
}
}

void avanzar(int distancia){
if(combustible >= distancia){ 
recorrido += distancia; // acumula la distancia recorrida
combustible -= distancia; // consume combustible al avanzar
System.out.println("La nave avanzo " + distancia + " Kms.");
} else {
System.out.println("No hay suficiente combustible para avanzar " + distancia + " Kms.");
}
}
}







    
    
    
    
