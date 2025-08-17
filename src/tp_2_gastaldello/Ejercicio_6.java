package tp_2_gastaldello;

import java.util.Scanner;

/**
 *
 * @author Kevin Gastaldello
 * 
 * 6. Contador de Positivos, Negativos y Ceros (for).
    Escribe un programa que pida al usuario ingresar 10 números enteros y
    cuente cuántos son positivos, negativos y cuántos son ceros.
    Ejemplo de entrada/salida:
    Ingrese el número 1: -5
    Ingrese el número 2: 3
    Ingrese el número 3: 0
    Ingrese el número 4: -1
    Ingrese el número 5: 6
    Ingrese el número 6: 0
    Ingrese el número 7: 9
    Ingrese el número 8: -3
    Ingrese el número 9: 4
    Ingrese el número 10: -8
    Resultados:
    Positivos: 4
    Negativos: 4
    Ceros: 2

 */
public class Ejercicio_6 {
    
    public static void ejecutar(){
        
        System.out.println("----Ejercicio 6----");
        
        Scanner scan = new Scanner(System.in);
        int positivos = 0;
        int negativos = 0;
        int ceros = 0;
        
        //pido numeros
        for (int i = 1; i <= 10; i++){
            System.out.println("Ingrese el numero " + i + ": ");
            String numeroTexto = scan.nextLine();
            int numero = Integer.parseInt(numeroTexto);
            if (numero > 0) {
                positivos ++;
            } else if (numero < 0) {
                negativos ++;
            } else {
                ceros ++;
            }
        }
        
        //muestro resultados
        System.out.println("Resultados:\nPositivos: " +positivos 
                            +"\nNegativos: " +negativos 
                            +"\nCeros: " +ceros);
    }

}
