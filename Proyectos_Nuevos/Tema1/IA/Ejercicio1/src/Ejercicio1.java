/*
Estructura y Comentarios: Crea una clase llamada CalculadoraSimple con su método main.
Añade un comentario de bloque al inicio explicando qué hace el programa, un comentario
Javadoc sobre el método principal y comentarios de línea explicando cada variable declarada.
 */
public class Ejercicio1 {
    public static void main (String[] args){
        //Declaramos dos variables con un numero
        int numero1 = 10;
        int numero2 = 7;
        //Hacemos una variable suma para sumar dos numeros y los mostramos en pantalla
        int suma = numero1 + numero2;
        System.out.println("La suma de los dos numeros da: " + suma);
        //Hacemos una variable resta para restar dos numeros y los mostramos en pantalla
        int resta = numero1 - numero2;
        System.out.println("La resta de los dos numeros da: " + resta);
        //Hacemos una variable multiplicar para multiplicar dos numeros y los mostramos en pantalla
        int multiplicacion = numero1 * numero2;
        System.out.println("La multiplicacion de los dos numeros da: " + multiplicacion);
        //Hacemos una variable dividir para dividir dos numeros y los mostramos en pantalla
        double division = (double) numero1 / numero2;
        System.out.println("La division de los dos numeros da: " + division);
    }
}
