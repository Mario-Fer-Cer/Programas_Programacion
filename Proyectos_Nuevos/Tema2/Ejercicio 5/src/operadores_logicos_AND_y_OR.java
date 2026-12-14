/*
Crea un programa que pida la edad del usuario y si tiene carnet de conducir (true/false).
Usa operadores lógicos para determinar si puede alquilar un coche (debe tener 21 años o más Y tener carnet).
 */
import java.util.Scanner;
public class operadores_logicos_AND_y_OR {
    public static void main (String[] args){
        //Inicializamos el Scanner
        Scanner scan = new Scanner(System.in);
        //Vamos a hacerle varias preguntas al usuario para saber si puede alquilar un vehiculo
        //1. Tiene la edad de conducir
        System.out.print("Que edad tienes: ");
        int edad = scan.nextInt();
        //2. Dispone de carnet de conducir
        System.out.print("Tienes carnet de conducir (Escribe true si es que si, si no false): ");
        boolean carnet = scan.nextBoolean();
        //Ahora vamos a realizar los calculos para ver si puede alquilar un coche
        boolean alquileredad = edad >= 21;
        System.out.println("Es mayor de 21: " + alquileredad);
        System.out.println("Tiene carnet: " + carnet);
        boolean alquiler = alquileredad == true && carnet == true;
        System.out.println("Puede alquilar el vehiciulo: " + alquiler);
    }
}
