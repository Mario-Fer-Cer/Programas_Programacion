/*
Crea un programa que pida al usuario su edad y si es estudiante (true/false).
Usa operadores lógicos (AND, OR, NOT) para determinar si puede acceder a diferentes descuentos:
descuento joven (menor de 26 años), descuento estudiante, o descuento especial (menor de 26 Y estudiante).
 */
import java.util.Scanner;
public class Operador_NOT_y_condiciones_compuestas {
    public static void main (String[] args){
        //Inicializamos el Scanner
        Scanner scan = new Scanner(System.in);
        //Preguntamos al usuario por su edad
        System.out.print("Que edad tienes: ");
        int edad = scan.nextInt();
        //Le pregutamos si es estudiante
        System.out.println("Responda la siguiente pregunta con true si es que si o false si es que no");
        System.out.print("Eres estudiante: ");
        boolean estudiante = scan.nextBoolean();
        //Mostramos por pantalla los resultados escritos
        boolean joven = edad <= 25;
        System.out.println("¿Es menor de 26 años?: " + joven);
        System.out.println("¿Es estudiante?: " + estudiante);
        boolean noestudiante = estudiante != true;
        System.out.println("¿No es estudiante?: " + noestudiante);
        //Ahora mostraremos por pantalla si dispone de los descuentos que tiene
        System.out.println("¿Tiene descuento joven?: " + joven);
        System.out.println("¿Tiene descuento de estudiante?: " + estudiante);
        //Calculamos si dispone del descuento especial
        boolean especial = joven == true && estudiante == true;
        System.out.println("¿Tiene descuento especial?: " + especial);
    }
}
