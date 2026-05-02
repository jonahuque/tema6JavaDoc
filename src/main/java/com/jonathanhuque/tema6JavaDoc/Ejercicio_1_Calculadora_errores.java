package com.jonathanhuque.tema6JavaDoc;



    /*
     * Clase
     * @author Germán Gascón <ggascon@gmail.com>
     */
    public class Ejercicio_1_Calculadora_errores {
        /*
         * suma
         *
         * @param x primer numero
         * @return
         */
        public int sumar(int a, int b) {
            return a + b;
        }

        /*
         * divide dos numeros
         *
         * @param a
         * @param b divisor
         * @throws Exception
         */
        public int dividir(int a, int b) {
            if (b == 0) {
                throw new ArithmeticException("División por cero");
            }
            return a / b;
        }
    }

/*
Errores detectados

1. Descripción de clase demasiado genérica
El comentario Clase no explica qué representa ni cuál es su propósito.

2. Descripción del método sumar demasiado corto
El texto suma es demasiado ambiguo y poco descriptivo.

3. Etiqueta @param incorrecta
Se documenta x, pero el método recibe a y b.

4. Falta mención del parámetro b en sumar
Todo parámetro debe documentarse.

5. Etiqueta @return vacía
Debe explicar qué devuelve el método.

6. Descripción del método dividir insuficiente
divide dos numeros debería describir mejor la operación.

7. Etiqueta @param a vacía
No explica qué representa el parámetro.

8. Etiqueta @throws Exception incorrecta
El método realmente lanza ArithmeticException, no Exception.
 */


