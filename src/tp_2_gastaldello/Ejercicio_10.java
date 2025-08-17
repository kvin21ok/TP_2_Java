package tp_2_gastaldello;

import java.util.Scanner;

/**
 *
 * @author Kevin Gastaldello
 * 
 * 10. Actualización de stock a partir de venta y recepción de productos.
    Crea un método actualizarStock(int stockActual, int cantidadVendida,
    int cantidadRecibida), que calcule el nuevo stock después de una venta y
    recepción
    de productos:
    NuevoStock = StockActual − CantidadVendida + CantidadRecibida
    NuevoStock = CantidadVendida + CantidadRecibida
    Desde main(), solicita al usuario el stock actual, la cantidad vendida y la
    cantidad recibida, y muestra el stock actualizado.
    Ejemplo de entrada/salida:
    Ingrese el stock actual del producto: 50
    Ingrese la cantidad vendida: 20
    Ingrese la cantidad recibida: 30
    El nuevo stock del producto es: 60
 */
public class Ejercicio_10 {
    
    public static int actualizarStock(int stockActual, int cantidadVendida, int cantidadRecibida) {
        return stockActual - cantidadVendida + cantidadRecibida;
    }
    
    public static void ejecutar(){
        
        System.out.println("----Ejercicio 10----");
        
        Scanner scan = new Scanner(System.in);
        
        //solicito los datos
        System.out.println("Ingrese el stock actual: ");
        String stockActualTexto = scan.nextLine();
        int stockActual = Integer.parseInt(stockActualTexto);
        
        System.out.println("Ingrese la cantidad vendida: ");
        String cantidadVendidaTexto = scan.nextLine();
        int cantidadVendida = Integer.parseInt(cantidadVendidaTexto);
        
        System.out.println("Ingrese la cantidad recibida: ");
        String cantidadRecibidaTexto = scan.nextLine();
        int cantidadRecibida = Integer.parseInt(cantidadRecibidaTexto);
        
        //calculo el stock nuevo
        int nuevoStock = actualizarStock(stockActual, cantidadVendida, cantidadRecibida);
        
        //muestro resultado
        System.out.println("El nuevo stock del producto es de " +nuevoStock);
    }

}
