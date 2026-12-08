import java.util.Scanner;
/*
Crea un programa con un array de 8 números decimales. Recorre el array con un bucle for para calcular la suma de todos los elementos.
Luego, calcula y muestra el promedio.
 */
public class Main {
    public static void main (String[] args){
        Scanner scan = new Scanner(System.in);
        //Inicializar las variables
        int ini;
        double suma = 0;
        int conteo = 0;
        double promedio;

        double [] numeros = new double[8];
        for (ini = 0; ini < numeros.length; ini++){
            conteo++;
            System.out.println("Introduce el numero " + conteo);
            numeros [ini] = scan.nextDouble();
        }
        for (double objeto : numeros){
            suma = suma+objeto;
        }
        System.out.println("La suma total es: " + suma);
        promedio = suma/8;
        System.out.println("El promedio es: " + promedio);

    }
}
