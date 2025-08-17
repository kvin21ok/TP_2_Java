package tp_2_gastaldello;

import java.util.Scanner;

/**
 *
 * @author Kevin Gastaldello
 * 
 * 11. Cálculo de descuento especial usando variable global.
    Declara una variable global Ejemplo de entrada/salida: = 0.10. Luego, crea un
    método calcularDescuentoEspecial(double precio) que use la variable global para
    calcular el descuento especial del 10%.
    Dentro del método, declara una variable local descuentoAplicado, almacena
    el valor del descuento y muestra el precio final con descuento.
    Ejemplo de entrada/salida:
    Ingrese el precio del producto: 200
    El descuento especial aplicado es: 20.0
    El precio final con descuento es: 180.0
 */
public class Ejercicio_11 {
    
    //variable global
    static double DESCUENTO_ESPECIAL = 0.10;
    
    //metodo que calcula y muestra el descuento
    public static void calcularDescuentoEspecial(double precio){
        
        //variable local
        double descuentoAplicado = precio * DESCUENTO_ESPECIAL;
        double precioFinal = precio - descuentoAplicado;
        
        System.out.println("El descuento especial aplicado es de $" +descuentoAplicado);
        System.out.println("El precio final es de $" +precioFinal);
    }
    
    public static void ejecutar(){
        
        System.out.println("----Ejercicio 11----");
        
        Scanner scan = new Scanner(System.in);
        
        //pido el precio
        System.out.println("Ingrese el precio del producto: ");
        String precioTexto = scan.nextLine();
        double precio = Double.parseDouble(precioTexto);
        
        //llamo al metodo
        calcularDescuentoEspecial(precio);
    }

}
