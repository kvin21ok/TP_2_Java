package tp_2_gastaldello;

/**
 *
 * @author Kevin Gastaldello
 * 
 * 12. Modificación de un array de precios y visualización de resultados.
    Crea un programa que:
    a. Declare e inicialice un array con los precios de algunos productos.
    b. Muestre los valores originales de los precios.
    c. Modifique el precio de un producto específico.
    d. Muestre los valores modificados.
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
    ✔ Recorrido del array con for-each para mostrar valores.
    ✔ Modificación de un valor en un array mediante un índice.
    ✔ Reimpresión del array después de la modificación.

 */
public class Ejercicio_12 {
    
    public static void ejecutar(){
        
        System.out.println("----Ejercicio 12----");
        
        //declaro e inicializo el array
        double [] precios = {199.99, 299.95, 149.75, 399.0, 89.99};
        
        //muestro precios originales del array
        System.out.println("Precios originales: ");
        for(double precio : precios){
            System.out.println("Precio: $" +precio);
        }
        
        //modifico un precio cualquiera (el tercero en este caso)
        precios[2] = 999.95;
        
        //vuelvo a mostrar precios
        System.out.println("Precios modificados: ");
        for(double precio : precios){
            System.out.println("Precio: $" +precio);
        }
    
    }
}
