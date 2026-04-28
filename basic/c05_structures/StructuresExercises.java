package basic.c05_structures;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Arrays;

/*
Clase 44 - Ejercicios: Estructuras
Vídeo: https://youtu.be/JOAqpdM36wI?t=15680
*/

public class StructuresExercises {

    public static void main(String[] args) {

        // 1. Crea un Array con 5 valores e imprime su longitud.

        //int[] miArray = {1,2,3,4,5};

        //System.out.println(miArray.length);

        // 2. Modifica uno de los valores del Array e imprime el valor del índice antes y después de modificarlo.

        //System.out.println(miArray[2]);

        //miArray[2] = 6;

        //System.out.println(miArray[2]);

        // 3. Crea un ArrayList vacío.

        //ArrayList<Integer> miArrayList = new ArrayList<>();

        // 4. Añade 4 valores al ArrayList y elimina uno a continuación.

        //miArrayList.add(1);
        //miArrayList.add(2);
        //miArrayList.add(3);
        //miArrayList.add(4);
        //miArrayList.remove(2);

        // 5. Crea un HashSet con 2 valores diferentes.

        //HashSet<Integer> miSet = new HashSet<>();

        //miSet.add(1);
        //miSet.add(2);

        // 6. Añade un nuevo valor repetido y otro sin repetir al HashSet.

        //HashSet<Integer> miSet = new HashSet<>();

        //miSet.add(1);
        //miSet.add(2);
        //miSet.add(1);
        //miSet.add(3);

        // 7. Elimina uno de los elementos del HashSet.

        // HashSet<Integer> miSet = new HashSet<>();

        // miSet.add(1);
        // miSet.add(2);
        // miSet.add(3);
        // miSet.add(4);
        // miSet.remove(2);

        //En el ArrayList, remove(1) borraba lo que hubiera en la posición 1. 📍

        //En el HashSet, remove(2) borra el valor 2 directamente, sin importar dónde esté (porque, como bien dijiste, no hay posiciones). 🎯


        // 8. Crea un HashMap donde la clave sea un nombre y el valor el número de teléfono. Añade tres contactos.

        // HashMap<String, Integer> myContacts = new HashMap<>();

        // myContacts.put("Fulanito", 123456789);
        // myContacts.put("Meganita", 987654321);
        // myContacts.put("Juanita", 555555555);

        // 9. Modifica uno de los contactos y elimina otro.

        // myContacts.put("Fulanito", 111222333);
        // myContacts.remove("Juanita");

        // Los mapas no permiten tener la misma clave dos veces. Por eso, si usamos el método .put() con una clave que ya existe, Java simplemente sobrescribe el valor antiguo con el nuevo que le pases. 🔄
        

        // 10. Dado un Array, transfórmalo en un ArrayList, a continuación en un HashSet y finalmente en un HashMap con clave y valor iguales.

        // Integer[] miArray = {1,2,3,4,5};

        // ArrayList<Integer> miArrayList = new ArrayList<>(Arrays.asList(miArray));
        // HashSet<Integer> myHashSet = new HashSet<>(miArrayList);
        // HashMap<Integer, Integer> myHashMap = new HashMap<>();

        // for (Integer number : myHashSet) {
        //     myHashMap.put(number, number);
        }

                                /*
                        * RESUMEN DE ESTRUCTURAS DE DATOS EN JAVA
                        * ---------------------------------------------------------------------------
                        * Estructura      | Característica clave           | Acceso/Modificación
                        * ----------------|--------------------------------|-------------------------
                        * Array 📏        | Tamaño fijo, muy rápido.       | array[i]
                        * ArrayList 📜    | Dinámico, mantiene el orden.   | .add(), .remove(index)
                        * HashSet 🚫👯    | Sin duplicados, sin orden.     | .add(), .remove(value)
                        * HashMap 🔑📖    | Parejas Clave-Valor.           | .put(k, v), .remove(key)
                        * ---------------------------------------------------------------------------
 */

    }
