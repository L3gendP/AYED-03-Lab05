package Ejercicio;

import java.util.ArrayList;
import java.util.List;

public class Utilidades {

    public static <T> List<T> invertirLista(List<T> lista) {
        if (lista == null) {
            return null;
        }

        List<T> listaInvertida = new ArrayList<>();
        
        for (int i = lista.size() - 1; i >= 0; i--) {
            listaInvertida.add(lista.get(i));
        }

        return listaInvertida;
    }

    public static void main(String[] args) {
        // Ejemplo con Strings
        List<String> frutas = List.of("Manzana", "Pera", "Banana");
        List<String> frutasInvertidas = invertirLista(frutas);
        
        System.out.println("Original: " + frutas);
        System.out.println("Invertida: " + frutasInvertidas);

        // Ejemplo con Integers
        List<Integer> numeros = List.of(10, 20, 30);
        System.out.println("Números invertidos: " + invertirLista(numeros));
    }
}