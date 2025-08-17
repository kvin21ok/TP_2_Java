package tp_2_gastaldello;

import java.util.Scanner;

/**
 *
 * @author Kevin Gastaldello
 * 
 * 
 * 8. Cálculo del Precio Final con impuesto y descuento.
    Crea un método calcularPrecioFinal(double impuesto, double
    descuento) que calcule el precio final de un producto en un e-commerce. La
    fórmula es:
    PrecioFinal = PrecioBase + (PrecioBase×Impuesto) − (PrecioBase×Descuento)
    PrecioFinal = PrecioBase + (PrecioBase \times Impuesto) - (PrecioBase \times
    Descuento)
    Desde main(), solicita el precio base del producto, el porcentaje de
    impuesto y el porcentaje de descuento, llama al método y muestra el precio
    final.
    Ejemplo de entrada/salida:
    Ingrese el precio base del producto: 100
    Ingrese el impuesto en porcentaje (Ejemplo: 10 para 10%): 10
    Ingrese el descuento en porcentaje (Ejemplo: 5 para 5%): 5
    El precio final del producto es: 105.0
 */
public class Ejercicio_8 {
    
    public static double calcularPrecioFinal(double precioBase, double impuesto, double descuento) {
        double impuestoDecimal = impuesto / 100.0;
        double descuentoDecimal = descuento / 100.0;
        
        return precioBase + (precioBase * impuestoDecimal) - (precioBase * descuentoDecimal);
    }
    
    public static void ejecutar(){
        
        System.out.println("----Ejercicio 8----");
        
        Scanner scan = new Scanner(System.in);
        
        //pedimos datos
        System.out.println("Ingrese el precio base del producto: ");
        String precioTexto = scan.nextLine();
        double precioBase = Double.parseDouble(precioTexto);
        
        System.out.println("Ingrese el impuesto en porcentaje (Ejemplo: 10 para %10): ");
        String impuestoTexto = scan.nextLine();
        double impuesto = Double.parseDouble(impuestoTexto);
        
        System.out.println("Ingrese el descuento en porcentaje (Ejemplo: 5 para %5): ");
        String descuentoTexto = scan.nextLine();
        double descuento = Double.parseDouble(descuentoTexto);
        
        //llamo al metodo
        double precioFinal = calcularPrecioFinal(precioBase, impuesto, descuento);
        
        //imprimo resultado
        System.out.println("El precio final del producto es: " +precioFinal);
        } 

}
