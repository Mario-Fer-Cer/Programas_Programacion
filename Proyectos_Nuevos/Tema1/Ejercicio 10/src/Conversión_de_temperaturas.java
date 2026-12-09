/*
Crea un programa que convierta una temperatura de grados Celsius a Fahrenheit. Usa una variable para la temperatura
en Celsius y muestra el resultado de la conversión.

La fórmula para convertir de Celsius a Fahrenheit es:
F = C × 9/5 + 32
 */
public class Conversión_de_temperaturas {
    public static void main (String[] args){
        // Vamos a crear las variables
        double grados = 25;
        //Vamos a calcular la temperatura en Fahrenheit
        double fahrenheit = grados * 9 / 5 + 32;
        //Vamos a mostrar el resultado por pantalla
        System.out.print("Temperatura en Grados Celsius: " + grados +
                "\nTemperatura en Fahrenheit: " + fahrenheit);
    }
}
