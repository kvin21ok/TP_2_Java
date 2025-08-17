package tp_2_gastaldello;

import java.util.Scanner;

/**
 *
 * @author Kevin Gastaldello
 * 
 * 1. Verificación de Año Bisiesto.
    Escribe un programa en Java que solicite al usuario un año y determine si es
    bisiesto. Un año es bisiesto si es divisible por 4, pero no por 100, salvo que sea
    divisible por 400.
    Ejemplo de entrada/salida:
    Ingrese un año: 2024
    El año 2024 es bisiesto.
    Ingrese un año: 1900
    El año 1900 no es bisiesto.
 */
public class Ejercicio_1 {
    
    public static void ejecutar(){
        
        System.out.println("----Ejercicio 1 ----");
        
        Scanner scan = new Scanner(System.in);
        
        //solicito un año        
        System.out.println("Ingrese un año: ");
        String anioTexto = scan.nextLine();
        int anio = Integer.parseInt(anioTexto);
        
        //evaluo las condiciones para saber si es o no bisiesto y muestro en pantalla
        if((anio % 4 == 0 && anio % 100 != 0) || (anio % 400 == 0)){
            System.out.println("El anio " +anio +" es bisiesto");
        }else{
            System.out.println("El anio " +anio +" NO es bisiesto");
        }
    }
}
