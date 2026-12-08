/*
Define cinco variables con diferentes tipos de datos (String, int, boolean, double, char)
y muestra tanto su valor como su tipo.
 */
public class Tipos_de_variables {
    public static void main (String [] args){
        //Definimos los diferentes tipos de variables que existen
        //int = numero entero
        int numero = 14;
        //double = numero decimal
        double decimal = 28.34;
        //boolean = Variable de verdadero o falso
        boolean disponible = true;
        //String = Variable que guarda una cadena de caracteres. La cadena debe de ir dentro de unas comillas dobles ""
        String nombre = "Julio";
        //char = Variable que enseña y muestra un solo caracter. El caracter debe de ir dentro de unas comillas simples ''
        char inicial = 'J';
        //Mostramos todos los tipos por pantalla
        System.out.println("Mi nombre es: " + nombre);
        System.out.println("Mi numero favorito es: " + numero);
        System.out.println("La temperatura fuera es de: " + decimal);
        System.out.println("Esta disponible este videojuego: " + disponible);
        System.out.print("Cual es la inicial del nombre de arriba: " + inicial);
    }
}
