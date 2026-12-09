/*
Escribe un programa que almacene la información de un producto (nombre, precio, código y disponibilidad)
y muestre estos datos formateados por consola.
 */
public class Información_de_un_producto {
    public static void main (String[] args){
        // Vamos a declarar las variables
        String nombre = "Mac book neo";
        double precio = 799.00;
        String codigo = "MBN-4892";
        boolean disponibilidad = true;
        // Vamos a mostrar los datos por pantalla
        System.out.println("INFORMACION DEL PRODUCTO");
        System.out.println("________________________");
        System.out.print("Nombre: " + nombre +
                "\nPrecio: " + precio +
                "\nCodigo de preducto: " + codigo +
                "\nEsta el producto disponible: " + disponibilidad);
    }
}
