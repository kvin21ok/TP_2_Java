package tp_2_gastaldello;

import java.util.Scanner;

/**
 *
 * @author Kevin Gastaldello
 * 
 * 2. Determinar el Mayor de Tres Números.
    Escribe un programa en Java que pida al usuario tres números enteros y
    determine cuál es el mayor.
    Ejemplo de entrada/salida:
    Ingrese el primer número: 8
    Ingrese el segundo número: 12
    Ingrese el tercer número: 5
    El mayor es: 12

 */
public class Ejercicio_2 {
    
    public static void ejecutar(){
        
        System.out.println("----Ejercicio 2----");
        
        Scanner scan = new Scanner(System.in);
        
        //pido numeros enteros
        System.out.println("Ingrese un numero: ");
        String num1Texto = scan.nextLine();
        int num1 = Integer.parseInt(num1Texto);
        System.out.println("Ingrese otro numero: ");
        String num2Texto = scan.nextLine();
        int num2 = Integer.parseInt(num2Texto);
        System.out.println("Ingrese el tercer numero: ");
        String num3Texto = scan.nextLine();
        int num3 = Integer.parseInt(num3Texto);
        
        //procedo a evaluarlos
        int mayor;
        if (num1 >= num2 && num1 >= num3) {
            mayor = num1;
        } else if (num2 >= num1 && num2 >= num3) {
            mayor = num2;
        } else {
            mayor = num3;
        }
        System.out.println("El mayor de los numeros ingresados es " +mayor);
    }

}
