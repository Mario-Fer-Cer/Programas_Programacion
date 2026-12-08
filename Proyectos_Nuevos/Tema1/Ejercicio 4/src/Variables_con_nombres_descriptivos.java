/*
Crea un programa que simule la información de un libro usando variables con nombres descriptivos.
Muestra toda la información del libro en la consola.
 */
public class Variables_con_nombres_descriptivos {
    public static void main (String[] args){
        // Creamos las variables
        // Dos Strings para el titulo del libor y nombre del autor
        String titulo = "El chico de la habitacion de al lado";
        String autor = "Mike Lightwood";
        // Dos int para el año que se publico el libro y las paginas que tiene
        int añoPublicacion = 2024;
        int numPaginas = 442;
        // Un boolean que muestre la disponibilidad del libro
        boolean disponibilidad = true;
        // Mostramos los resultados por pantalla
        System.out.println("Libro");
        System.out.println("Titulo del libro: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Año de publicacion: " + añoPublicacion);
        System.out.println("Numero de paginas: " + numPaginas);
        System.out.print("Esta disponible para prestamo: " + disponibilidad);
    }
}
