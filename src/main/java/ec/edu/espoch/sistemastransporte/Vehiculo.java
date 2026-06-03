/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.sistemastransporte;



public abstract class Vehiculo {
public abstract void transportar();
    

public double calcularDistancia(double velocidad){
    
   return velocidad * 1.0;
}
public double calcularDistancia(double velocidad , double tiempo){
    
    return velocidad * tiempo ;
    
}
public double calcularDistancia(double velocidad , double tiempo , double eficiencia){
    
    return (velocidad * tiempo) * eficiencia;
    
}

}