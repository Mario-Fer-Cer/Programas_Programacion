/*
Escribe un programa que declare dos variables numéricas, realice las operaciones básicas
(suma, resta, multiplicación y división) y muestre los resultados por consola.
 */
public class Operaciones_aritmeticas_simples {
    public static void main (String[] args){
        // Vamos a crear dos variables con los numeros que vamos a operar
        int numero1 = 22;
        int numero2 = 12;
        System.out.println("Los numeros que vamos a operar son: " + numero1 + " " + numero2);
        // Vamos a operarlos desde sus respectivas variables
        System.out.println("OPERACIONES");
        // Suma
        int suma = numero1 + numero2;
        // Resta
        int resta = numero1 - numero2;
        // Multiplicacion
        int multiplicacion = numero1 * numero2;
        // Division
        double division = (double) numero1 / numero2;
        //Mostramos los resultados por pantalla
        System.out.println("El resultado de la suma es: " + suma);
        System.out.println("El resultado de la resta es: " + resta);
        System.out.println("El resultado de la multiplicaicon es: " + multiplicacion);
        System.out.print("El resultado de la division es: " + division);
    }
}
