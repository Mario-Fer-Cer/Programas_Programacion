/*
Crea un programa que use constantes para almacenar información que no debe cambiar
(como el valor de PI o el nombre de una aplicación) y variables para información que puede cambiar.
Muestra todos los valores.
 */
public class Declaración_y_uso_de_constantes {
    public static void main (String[] args){
       /*
       Declaramos las variables pero en este caso vamos a declararlas de tal forma que las variables que no
       modificadas vamos a poner una cosntante que en java se hace poniendo al principio "final"
        */
        // sistema no va a ser modificado por lo cual se añade constante
        final String sistema = "Mac OS";
        // La version de un sistema operativao si que se puede modificar por lo cual no se añade como constante
        String version = "27.2.1";
        // El valor del numero PI es constante por lo cual constante
        final double valorPI = Math.PI; // Math.PI muestra por pantalla el numero PI
        // El usuario que esta utilizando una aplicacion puede variar
        String usuario = "Julia";
        // El nivel de un personaje y su puntuacion pueden mejorar... Pues si
        int nivel = 1;
        int puntuacion = 0;
        System.out.println("Nombre del sistema operativo: " + sistema);
        System.out.println("Version del sistema operativo: " + version);
        System.out.println("¿Cual es el valor de PI?: " + valorPI);
        System.out.println("¿Que usuario esta conectado ahora?: " + usuario);
        System.out.println("¿Cual es su nivel?: " + nivel);
        System.out.println("¿Y su puntuacion?: " + puntuacion);
        //Vamos a modificar las variables que si se puedan
        usuario = "Juanjo";
        nivel = 2;
        puntuacion = 150;
        /*
        En caso de que decidieramos hacer
        sistema = "Iphone OS";
        Nos daria un error de ejecucion ya que al ser una constante (final) no se puede modificar
         */
        System.out.println("¿Que usuario esta conectado ahora?: " + usuario);
        System.out.println("¿Cual es su nivel?: " + nivel);
        System.out.print("¿Y su puntuacion?: " + puntuacion);
    }
}
