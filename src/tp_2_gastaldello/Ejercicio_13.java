package tp_2_gastaldello;

/**
 *
 * @author Kevin Gastaldello
 * 
 * 13. Impresión recursiva de arrays antes y después de modificar un elemento.
    Crea un programa que:
    a. Declare e inicialice un array con los precios de algunos productos.
    b. Use una función recursiva para mostrar los precios originales.
    c. Modifique el precio de un producto específico.
    d. Use otra función recursiva para mostrar los valores modificados.
    Salida esperada:
    Precios originales:
    Precio: $199.99
    Precio: $299.5
    Precio: $149.75
    Precio: $399.0
    Precio: $89.99
    Precios modificados:
    Precio: $199.99
    Precio: $299.5
    Precio: $129.99
    Precio: $399.0
    Precio: $89.99
    Conceptos Clave Aplicados:
    ✔ Uso de arrays (double[]) para almacenar valores.
    ✔ Recorrido del array con una función recursiva en lugar de un bucle.
    ✔ Modificación de un valor en un array mediante un índice.
    ✔ Uso de un índice como parámetro en la recursión para recorrer el
    array.

 */
public class Ejercicio_13 {
    
    public static void mostrarPreciosRecursivo(double [] array, int indice){
        
        //funcion recursiva para mostrar los precios
        if (indice >= array.length){
            return; //caso base que termina la recursion
        }      
        
        System.out.println("Precio: $" +array[indice]);
        mostrarPreciosRecursivo(array, indice + 1); //llamada recursiva con el indice siguiente
    }
    
    public static void ejecutar(){
        
        System.out.println("----Ejercicio 13----");
        
        //declaro e inicializo el array
        double [] precios = {199.99, 299.95, 149.75, 399.0, 89.99};
        
        //muestro el array con funcion recursiva
        System.out.println("Precios originales: ");
        mostrarPreciosRecursivo(precios, 0);
        
        //modofico el quinto precio
        precios[4] = 987.33;
        
        //muestro precios modificados con funcion recursiva
        System.out.println("Precios modificados: ");
        mostrarPreciosRecursivo(precios, 0);
        
    }

}
