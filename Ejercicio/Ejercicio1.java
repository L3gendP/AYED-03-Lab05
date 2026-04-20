package Ejercicio;

import java.util.List;

public class Buscador {

    public static <T> boolean buscarElemento(List<T> lista, T valor) {
        if (lista == null || valor == null) {
            return false;
        }

        for (T elemento : lista) {
            if (elemento.equals(valor)) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        // Ejemplo con Enteros
        List<Integer> numeros = List.of(1, 2, 3, 4, 5);
        System.out.println("¿Contiene el 3?: " + buscarElemento(numeros, 3)); // true

        // Ejemplo con Strings
        List<String> nombres = List.of("Java", "Python", "C++");
        System.out.println("¿Contiene 'Ruby'?: " + buscarElemento(nombres, "Ruby")); // false
    }
}