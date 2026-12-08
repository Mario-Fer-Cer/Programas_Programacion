/*
División Entera y Casting: Escribe un programa que calcule el porcentaje de respuestas correctas
en un examen de 40 preguntas donde se acertaron 29. Realiza el cálculo primero sin casting
(provocando división entera) y luego aplicando (double) para obtener el resultado decimal exacto.
 */
public class Ejercicio3 {
    public static void main (String[] args){
        //Creamos las variables del total del examen y el total de respuestas
        int totalexamen = 40;
        int totalrespuestas = 29;
        //Calculamos el porcentaje sin casting
        int porcentajesincast = (100 * totalrespuestas) / totalexamen;
        //Calculamos el porcentaje con casting
        double porcentajecast = ((double) totalrespuestas/totalexamen) * 100;
        System.out.println("El porcentaje de respuestas es de: " + porcentajecast);
    }
}
