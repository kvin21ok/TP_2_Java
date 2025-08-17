package tp_2_gastaldello;

import java.util.Scanner;

/**
 *
 * @author Kevin Gastaldello
 * 
 * 9. Composición de funciones para calcular costo de envío y total de compra.
        a. calcularCostoEnvio(double peso, String zona): Calcula el costo de
    envío basado en la zona de envío (Nacional o Internacional) y el peso del
    paquete.
    Nacional: $5 por kg
    Internacional: $10 por kg
        b. calcularTotalCompra(double precioProducto, double
    costoEnvio): Usa calcularCostoEnvio para sumar el costo del producto con
    el costo de envío.
        Desde main(), solicita el peso del paquete, la zona de envío y el precio
    del producto. Luego, muestra el total a pagar.
    Ejemplo de entrada/salida:
    Ingrese el precio del producto: 50
    Ingrese el peso del paquete en kg: 2
    Ingrese la zona de envío (Nacional/Internacional): Nacional
    El costo de envío es: 10.0
    El total a pagar es: 60.0
 */
public class Ejercicio_9 {
    
    public static double calcularCostoEnvio(double peso, String zona) {
        
        double costoPorKg;
        
        if (zona.equalsIgnoreCase("Nacional")) {
            costoPorKg = 5.0;
        } else if (zona.equalsIgnoreCase("Internacional")) {
            costoPorKg = 10.0;
        } else {
            System.out.println("Zona invalida, se considerara precio Nacional por defecto");
            costoPorKg = 5.0;
        }
        return peso * costoPorKg;
    }
    
    public static double calcularTotalCompra(double precioProducto, double costoEnvio) {
        
        return precioProducto + costoEnvio;
    }
    
    public static void ejecutar(){
        
        System.out.println("----Ejercicio 9----");
        
        Scanner scan = new Scanner(System.in);
        
        //pido datos
        System.out.println("Ingrese el precio del producto: ");
        String precioTexto = scan.nextLine();
        double precio = Double.parseDouble(precioTexto);
        
        System.out.println("Ingrese el peso del paquete en kg: ");
        String pesoTexto = scan.nextLine();
        double peso = Double.parseDouble(pesoTexto);
        
        System.out.println("Ingrese la zona de envio (Nacional / Internacional): ");
        String zona = scan.nextLine();
        
        //calculo envio
        double costoEnvio = calcularCostoEnvio(peso, zona);
        double total = calcularTotalCompra(precio, costoEnvio);
        
        //muestro resultados
        System.out.println("El costo de envio es " +costoEnvio);
        System.out.println("El total a pagar es " +total);
    }

}
