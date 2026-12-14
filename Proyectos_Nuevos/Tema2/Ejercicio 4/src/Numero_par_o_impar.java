/*
Desarrolla un programa que pida un número al usuario y determine si es par o impar usando el operador módulo.
Muestra el resultado por consola.
 */
import java.util.Scanner;
public class Numero_par_o_impar {
    public static void main (String[] args){
        //Inicializamos el Scanner
        Scanner scan = new Scanner(System.in);
        //Pedimos al usuario un numero
        System.out.print("Introduce un numero: ");
        int numero = scan.nextInt();
        //Realizamos la operacion para saber si el numero es par o impar
        numero %= 2;
        boolean resultado = numero == 0;
        System.out.println("El numero es par: " + resultado);

    }
}
