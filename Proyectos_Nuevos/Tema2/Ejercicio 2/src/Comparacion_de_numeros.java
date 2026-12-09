/*
Escribe un programa que pida dos números al usuario y muestre el resultado de todas las comparaciones relacionales
entre ellos (mayor que, menor que, igual, diferente, mayor o igual, menor o igual).
 */
import java.util.Scanner;
public class Comparacion_de_numeros {
    public static void main (String[] args){
        // Vamos a crear el Scanner
        Scanner scan = new Scanner(System.in);
        // Vamos a pedirle al usuario que nos ecriba 2 numeros
        System.out.println("Escribe el primer numero: ");
        int numero1 = scan.nextInt();
        System.out.println("Escribe el segundo numero: ");
        int numero2 = scan.nextInt();
        // Vamos a empezar a comparar numeros
        // Mayor que
        boolean mayorque = numero1 > numero2;
        // Menor que
        boolean menorque = numero1 < numero2;
        // igual
        boolean igual = numero1 == numero2;
        // diferente
        boolean diferente = numero1 != numero2;
        // Mayor o igual
        boolean mayorigual = numero1 >= numero2;
        // Menor o igual
        boolean menorigual = numero1 <= numero2;
        // Ahora solo falta mostrar los resultados por pantalla
        System.out.print("¿" + numero1 + " Es mayor que " + numero2 + "?: " + mayorque +
                "\n¿" + numero1 + " Es menor que " + numero2 + "?: " + menorque +
                "\n¿" + numero1 + " Es igual que " + numero2 + "?: " + igual +
                "\n¿" + numero1 + " Es diferente que " + numero2 + "?: " + diferente +
                "\n¿" + numero1 + " Es mayor o igual que " + numero2 + "?: " + mayorigual +
                "\n¿" + numero1 + " Es menor o igual que " + numero2 + "?: " + menorigual);
    }
}
