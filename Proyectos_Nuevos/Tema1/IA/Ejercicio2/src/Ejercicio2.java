/*
Variables y Constantes: Declara variables de tipos int, double, boolean y char para almacenar datos de un producto
(cantidad, precio, si está disponible, código de categoría). Define una constante final double DESCUENTO = 0.15;.
 */
public class Ejercicio2 {
    public static void main (String[] args){
        //Declaramos las variables del producto
        int cantidad = 4;
        double precio = 2.57;
        boolean disponibilidad = true;
        char letra = 'g';
        String nombre = "Grosellas";
        //Añadimos una variable de descuento, para descontar al precio final un porcentaje
        double descuento = 0.15;
        //Calculamos el total de los productos
        double totalsindescuento = (double) cantidad * precio;
        //Aplicamos el descuento
        double descuentototal = totalsindescuento * descuento;
        //Restamos el total sin  el descuento con el descuento
        double totalreal = totalsindescuento - descuentototal;
        System.out.println("El total del producto " + nombre + " es de: " + totalreal);
    }
}
