package tp_2_gastaldello;

import java.util.Scanner;

/**
 *
 * @author Kevin Gastaldello
 * 
 * 4. Calculadora de Descuento según categoría.
    Escribe un programa que solicite al usuario el precio de un producto y
    su categoría (A, B o C).
    Luego, aplique los siguientes descuentos:
    Categoría A: 10% de descuento
    Categoría B: 15% de descuento
    Categoría C: 20% de descuento
    El programa debe mostrar el precio original, el descuento aplicado y el
    precio final
    Ejemplo de entrada/salida:
    Ingrese el precio del producto: 1000
    Ingrese la categoría del producto (A, B o C): B
    Descuento aplicado: 15%
    Precio final: 850.0

 */
public class Ejercicio_4 {
    
    public static void ejecutar(){
        
        System.out.println("----Ejercicio 4----");
        
        Scanner scan = new Scanner(System.in);
        
        //pido precio
        System.out.println("Ingrese el precio: ");
        String precioTexto = scan.nextLine();
        double precio = Double.parseDouble(precioTexto);
        //pido categoria
        System.out.println("Ingrese la categoria (A, B, C): ");
        String categoria = scan.nextLine().toUpperCase();
        
        //procedo a evaluar
        double descuento;
        switch(categoria) {
            case "A":
                descuento = 0.10;
                break;
            case "B":
                descuento = 0.15;
                break;
            case "C":
                descuento = 0.20;
                break;
            default:
                System.out.println("Categoria invalida");
                return;
        }
        double precioFinal = precio * (1 - descuento);
        System.out.println("Descuento aplicado: %" +(descuento * 100));
        System.out.println("Precio final: " +precioFinal);
    }

}
