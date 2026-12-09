/*
Crea un programa que pida al usuario dos números enteros por consola y muestre el resultado de las cinco
operaciones aritméticas básicas: suma, resta, multiplicación, división y módulo (resto).
 */
import java.util.Scanner;
public class Operadores_aritmeticos_basicos {
    public static void main (String[] args){
        // Vamos a empezar creando el Scanner
        Scanner scan = new Scanner(System.in);
        // Ahora vamos a pedir a los usuarios que nos escriban dos numeros
        System.out.println("Escribe el primer numero a operar: ");
        int numero1 = scan.nextInt();
        System.out.println("Escribe el segundo numero a operar: ");
        int numero2 = scan.nextInt();
        // Ahora vamos a llevar a cabo las 5 operaciones que se nos pide
        int suma = numero1 + numero2;
        int resta = numero1 - numero2;
        int multiplicacion = numero1 * numero2;
        double division = (double) numero1 / numero2;
        double resto = (double) numero1 % numero2;
        // Una vez tengamos todas las operaciones hechas mostramos en pantalla los resultados
        System.out.print("El resultado de la suma es: " + suma +
                "\nEl resultado de la resta es: " + resta +
                "\nEl resultado de la multiplicacion es: " + multiplicacion +
                "\nEl resultado de la division es: " + division +
                "\nEl resto de la division es: " + resto);
    }
}
