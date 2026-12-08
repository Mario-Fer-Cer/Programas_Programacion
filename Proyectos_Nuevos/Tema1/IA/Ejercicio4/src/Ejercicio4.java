/*
Precedencia y Operadores: Traza a mano y luego comprueba en código el resultado de la expresión
int a = 5; int b = a++ + ++a * 2;. Explica paso a paso cómo actúan los incrementos postfijo y prefijo
junto con la precedencia del operador multiplicativo.
 */
public class Ejercicio4 {
    public static void main (String[] args){
        int a = 5;
        int b = a++ + ++a * 2;
        System.out.println(b);
/*
El ejercicio 4 sirve para entender cómo evalúa Java los incrementos y la precedencia matemática paso a paso,
leyendo siempre de izquierda a derecha.

Partimos de int a = 5; y evaluamos int b = a++ + ++a * 2;:

Primer operando (a++): Es un incremento postfijo (va detrás). Entrega el valor actual que tiene a (que es 5)
para usarlo en la cuenta, e inmediatamente después incrementa a en memoria, dejándola en 6.

Segundo operando (++a): Es un incremento prefijo (va delante). Como a valía 6, primero la incrementa a 7 y
luego entrega ese 7 para la operación.

Multiplicación (* 2): Por reglas de precedencia, la multiplicación se hace antes que la suma.
Así que multiplicamos el valor entregado por el segundo operando: 7 * 2 = 14.

Suma final: Sumamos el primer valor entregado (5) al resultado de la multiplicación (14): 5 + 14 = 19.

Al terminar, b vale 19 y a queda valiendo 7.
 */
    }
}
