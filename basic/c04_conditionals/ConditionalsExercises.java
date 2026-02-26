package basic.c04_conditionals;

/*
Clase 38 - Ejercicios: Condicionales
Vídeo: https://youtu.be/JOAqpdM36wI?t=11021
*/

public class ConditionalsExercises {

    public static void main(String[] args) {

        // 1. Establece la edad de un usuario y muestra si puede votar (mayor o igual a 18).

        /*
        int edad = 17;

        if (edad >= 18) {
        System.out.println("El usuario es apto para votar");
        }
        else {
            System.out.println("No tiene la edad suficiente");
        } 
        */

        // 2. Declara dos números y muestra cuál es mayor, o si son iguales.

        /*
        int a = 22;
        int b = 22;

        if (a > b) {
            System.out.println("El primero es es mayor");
        }
        else if (a < b) {
            System.out.println("El segundo es es mayor");
        }
        else {
            System.out.println("Son exactamente iguales");
        } */


        // 3. Dado un número, verifica si es positivo, negativo o cero.

        /*
        int a = 0;

        if ( a > 0 ) {
            System.out.println("El número es positivo");
        }
        else if ( a < 0) {
            System.out.println("El número es negativo");
        }
        else {
            System.out.println("El número es 0");
        }
        */

        // 4. Crea un programa que diga si un número es par o impar.

        /* 
        int c = 28;

        if ( c % 2 == 0) {
            System.out.println("El número es par");
        }
        else {
            System.out.println("El número es impar");
        }
        */

        // 5. Verifica si un número está en el rango de 1 a 100.

        /* 
        int d = 42;

        if ( d >= 1 && d <= 100) {
            System.out.println("El número está en rango");
        }
        else {
            System.out.println("El número está fuera de rango");
        }
        */

        // 6. Declara una variable con el día de la semana (1-7) y muestra su nombre con switch.

        /*int day = 13;

        switch (day) {
            case 1 : System.out.println("lunes");
            break;
            case 2 : System.out.println("martes");
            break;
            case 3 : System.out.println("miércoles");
            break;
            case 4 : System.out.println("jueves");
            break;
            case 5 : System.out.println("viernes");
            break;
            case 6 : System.out.println("sábado");
            break;
            case 7 : System.out.println("domingo");
            break;
            default: System.out.println("Día no válido");
        }*/


        // 7. Simula un sistema de notas: muestra "Sobresaliente", "Aprobado" o "Suspenso" según la nota (0-100).

        /*
        String s = ("sobresaliente");
        String a = ("aprobado");
        String sus = ("suspenso");

        int nota = 95;

        if (nota >= 90) {
            System.out.println("Tienes un " + s);
        }
        else if (nota < 50) {
            System.out.println("Tienes un " + sus);
        }
        else {
            System.out.println("Tienes un " + a);
        }
        */

        // 8. Escribe un programa que determine si puedes entrar al cine: debes tener al menos 15 años o ir acompañado.

        /*
        int edad = 14;
        boolean acompañado = true;

        if (edad >= 15 || acompañado) {
            System.out.println("Puedes pasar al cine");
        }
        else {
            System.out.println("No puedes pasar al cine");
        }
        */

        // 9. Crea un programa que diga si una letra es vocal o consonante.

        
        //Para comparar el contenido de un texto, usamos un método especial llamado .equals().

        /* 
        String a = ("vocal");
        String e = ("vocal");
        String i = ("vocal");
        String o = ("vocal");
        String u = ("vocal");


        String letra = ("8");

        if (letra.equals("a") || letra.equals("e") || letra.equals("i") || letra.equals("o") || letra.equals("u")) {
            System.out.println("La letra es vocal");
        }
        else if (letra.matches("[a-zA-Z]")) {
            System.out.println("La letra es consonante");
        }
        else {
            System.out.println("Introduce el caracter correcto");
        }
        */

        // 10. Usa tres variables a, b, c y muestra cuál es el mayor de las tres.

        /*
        int a = 10;
        int b = 10;
        int c = 10;

        if (a == b && b == c ) {
            System.out.println("¡Tenemos un empate triple!");
        }
        else if (a == b && a > c) {
            System.out.println("Empate entre A y B");
        }
        else if (b == c && b > a) {
            System.out.println("Empate entre B y C");
        }
        else if (a == c && a > b) {
            System.out.println("Empate entre A y C");
        }
        else if (b >= a && b >= c) {
            System.out.println("B es el mayor");
        }
        else if (a >= b && a >= c) {
            System.out.println("A es el mayor");
        }
        else {
            System.out.println("C es el mayor");
        }
    }
    */
}
