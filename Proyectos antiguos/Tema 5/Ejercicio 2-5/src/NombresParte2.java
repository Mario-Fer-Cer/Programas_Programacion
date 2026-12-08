public class NombresParte2 {
    /*
    Ejercicio 1. Crea una clase llamada Persona con dos atributos: nombre y edad. Define un constructor que inicialice estos atributos.
    En el método main, crea un objeto de tipo Persona y muestra sus datos.
    Ejercicio 2. Amplía la clase Persona del ejercicio anterior añadiendo métodos getter y setter para los atributos nombre y edad.
    Crea un objeto, modifica sus valores usando los setters y muestra los datos usando los getters.
     */
    public static void main(String[] args){
        Persona datos = new Persona("Ana",30);
        System.out.println("Los datos de la persona son: ");
        System.out.println("Nombre: " + datos.nombre);
        System.out.println("edad: " + datos.edad);
        Persona datos2 = new Persona("Maria", 28);
        System.out.println("Los datos de la persona son: ");
        System.out.println("Nombre: " + datos2.nombre);
        System.out.println("edad: " + datos2.edad);
    }
    public static class Persona {

        private String nombre;
        private int edad;

        public Persona(String nombre, int edad) {
            this.nombre = nombre;
            this.edad = edad;
        }
        public void setEdad (int edad){
            if (edad >= 0 ){
                this.edad = edad;
            }
        }
        public int getEdad(){
            return edad;
        }

    }
}
