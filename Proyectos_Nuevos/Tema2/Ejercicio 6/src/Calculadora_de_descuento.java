/*
Escribe un programa que pida el precio de un producto y el porcentaje de descuento.
Calcula el precio final después del descuento usando operadores aritméticos y muestra todos los pasos del cálculo.
 */
import java.util.Scanner;
public class Calculadora_de_descuento {
    public static void main (String[] args){
        //Inicializamos el Scanner
        Scanner scan = new Scanner(System.in);
        //Vamos a preguntarle al usuario el precio del producto y el descuento que tiene
        //Precio del productp
        System.out.print("Que precio tiene el producto: ");
        double precio = scan.nextDouble();
        //Descuento
        System.out.print("Que descuento tiene este producto: ");
        int descuento = scan.nextInt();
        //Vamos a calcular el descuento del producto
        System.out.println("Precio total del producto: " + precio + "€");
        //Calculo de cuento es el descuento
        double cuantodescuento = (precio * descuento) / 100;
        System.out.println("EL descuento es de: " + cuantodescuento + "€");
        //Calculo total del precio
        double total = precio - cuantodescuento;
        System.out.println("El valor total del producto es de: " + total + "€");
    }
}
