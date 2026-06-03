/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package ec.edu.espoch.sistemastransporte;

/**
 *
 * @author USER
 */
    public class SistemasTransporte {

         public static void main(String[] args) {
            Vehiculo carro = new Carro();
            Vehiculo moto = new Moto();
            Vehiculo avion = new Avion();
            Vehiculo [] vehiculos = {carro, moto, avion};
            for (Vehiculo vehiculo : vehiculos) {
                vehiculo.transportar();

                System.out.println("Distancia con velocidad: " + vehiculo.calcularDistancia(50));

                System.out.println("Distancia con velocidad y tiempo: "+ vehiculo.calcularDistancia(50, 2));

                System.out.println("Distancia con velocidad, tiempo y eficiencia: " + vehiculo.calcularDistancia(50, 2, 0.8));

            }
        }
    }