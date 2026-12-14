/*
Crea un programa que declare una variable con valor inicial 100 y aplique diferentes operadores
de asignación compuesta (+=, -=, *=, /=). Muestra el valor de la variable después de cada operación.
 */
public class Operadores_de_asignación_compuesta {
    public static void main (String[] args){
        //Creamos la variable inicial
        int valorini = 100;
        int valor = valorini;
        System.out.println("Valor inicial: " + valor);
        //Vamos a empezar a calcular ese valor inicia con los operadores de asignacion compuesta y a mostrar su valor
        //Suma
        valor += 50;
        System.out.println("El valor actual despues de realizar la suma es: " + valor);
        //Resta
        valor -= 30;
        System.out.println("El valor actual despues de realizar la resta es: " + valor);
        //Multiplicacion
        valor *= 2;
        System.out.println("El valor actual despues de realizar la multiplicacion es: " + valor);
        //Division
        valor /= 4;
        System.out.println("El valor actual despues de realizar la division es: " + valor);
        //Resto
        valor %= 2 ;
        System.out.println("El valor actual despues de realizar el resto es: " + valor);
    }
}
