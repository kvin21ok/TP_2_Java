package tp_2_gastaldello;

import java.util.Scanner;

/**
 *
 * @author Kevin Gastaldello
 * 
 * 5. Suma de Números Pares (while).
    Escribe un programa que solicite números al usuario y sume solo los
    números pares. El ciclo debe continuar hasta que el usuario ingrese el número
    0, momento en el que se debe mostrar la suma total de los pares ingresados.
    Ejemplo de entrada/salida:
    Ingrese un número (0 para terminar): 4
    Ingrese un número (0 para terminar): 7
    Ingrese un número (0 para terminar): 2
    Ingrese un número (0 para terminar): 0
    La suma de los números pares es: 6
 */
public class Ejercicio_5 {
    
    public static void ejecutar(){
        
        System.out.println("----Ejercicio 5----");
        
        Scanner scan = new Scanner(System.in);
        
        //pido numeros
        int numero;
        int sumaPares = 0;
        do {
            System.out.println("Ingrese numeros (0 para terminar): ");
            String entradaTexto = scan.nextLine();
            numero = Integer.parseInt(entradaTexto);        
            //sumo los pares
            if(numero % 2 == 0 && numero != 0) {
                sumaPares += numero;
                }
            } while (numero != 0);
        
        //muestro
        System.out.println("La suma de los pares ingresados es " +sumaPares);
    }
}
