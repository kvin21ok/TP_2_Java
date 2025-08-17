package tp_2_gastaldello;

import java.util.Scanner;

/**
 *
 * @author Kevin Gastaldello
 * 
 * 7. Validación de Nota entre 0 y 10 (do-while).
    Escribe un programa que solicite al usuario una nota entre 0 y 10. Si el
    usuario ingresa un número fuera de este rango, debe seguir pidiéndole la nota
    hasta que ingrese un valor válido.
    Ejemplo de entrada/salida:
    Ingrese una nota (0-10): 15
    Error: Nota inválida. Ingrese una nota entre 0 y 10.
    Ingrese una nota (0-10): -2
    Error: Nota inválida. Ingrese una nota entre 0 y 10.
    Ingrese una nota (0-10): 8
    Nota guardada correctamente.
 */
public class Ejercicio_7 {
    
    public static void ejecutar(){
        
        System.out.println("----Ejercicio 7----");
        
        Scanner scan = new Scanner(System.in);
        
        int nota;
        
        //pido nota
        do{
            System.out.println("Ingrese una nota (0 - 10): ");
            String notaTexto = scan.nextLine();
            nota = Integer.parseInt(notaTexto);
            //evaluo
            if (nota < 0 || nota > 10) {
                System.out.println("Error: nota invalida. Ingrese una nota entre 0 y 10");
            }
        } while (nota < 0 || nota > 10);
        
        //muestro resultado
        System.out.println("Nota guardada correctamente!");
        
        } 

}
