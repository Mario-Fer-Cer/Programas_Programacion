/*
Crea un programa que almacene tu información personal
(nombre, apellido, edad y ciudad) en variables y muestre un mensaje de presentación por consola.
 */
public class Presentación_personal {
    public static void main (String[] args){
        // Primero vamos a crear las variables
        String nombre = "Jaime";
        String apellido = "Sanjuan";
        int edad = 20;
        String ciudad = "Castellon";
        // Ahora vamos a crear un print pra mostrar los datos de forma correcta
        System.out.print("Hola, me llamo: " + nombre + " " + apellido +
         "\nTengo " + edad + " y vivo en " + ciudad);
        // Entre el nombre y el apellido hemos tenido que poner unas " " esto es para poner un espacio entre ellos
        // Para hacer un salto de linea en un solo print tenemoc que poner "\n"
    }
}
