/*
Desarrolla un programa que calcule el área de un rectángulo. Declara variables para la base y la altura,
y muestra el resultado del cálculo.
 */
public class Calculadora_de_area_de_un_rectangulo {
    public static void main (String[] args){
        // Declaramos las variables
        int base = 5;
        int altura = 3;
        // Vamos a calcular el area del rectangulo que es base X altura
        int area = base * altura;
        // Vamos a enseñar el resultado por pantalla
        System.out.print("Base del rectangulo: " + base +
                "\nAltura del rectangulo: " + altura +
                "\nEl area del rectangulo es de: " + area);

    }
}
