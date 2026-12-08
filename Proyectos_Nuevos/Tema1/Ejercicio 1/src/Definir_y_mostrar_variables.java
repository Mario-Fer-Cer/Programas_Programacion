/*
Crea un programa que defina tres variables: nombre, edad y ciudad.
Asigna valores a cada una y muestra su contenido en la consola.
 */
public class Definir_y_mostrar_variables {
    public static void main (String [] args){
        //Creamos las variables
        String nombre = "Maria";
        int edad = 23;
        String ciudad = "Avila";
        // Ahora mostramos el resultado por pantalla
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        //El Ultimo print mejor ponerlo sin ln (para que el programa no gaste recursos tontamente)
        System.out.print("Vive en: " + ciudad);
    }
}
