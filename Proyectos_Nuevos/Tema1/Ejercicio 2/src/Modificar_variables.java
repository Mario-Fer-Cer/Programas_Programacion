/*
Crea un programa que defina una variable llamada puntuación con valor inicial 0.
Luego, modifica su valor tres veces y muestra el resultado final.
 */
public class Modificar_variables {
    public static void main (String [] args){
        //Creamos el punto de partida de la variable
        int puntuacion = 0;
        System.out.println("La puntuacion inicial es: " + puntuacion);
        // Cambiamos el valor de la variable a otro
        puntuacion = 5;
        System.out.println("Modificacion 1: " + puntuacion);
        //Volvemos a modificar la variable
        puntuacion = 10;
        System.out.println("Modificacion 2: " + puntuacion);
        //Ultima modificacion
        puntuacion = 15;
        System.out.print("La ultima modificacion es de: " + puntuacion);
    }
}
