package Ejercicio;

public class Ejercicio3 {
    static class Node<T> {
        T data;
        Node<T> next;
        Node(T data) { this.data = data; }
    }

    public static <T> Node<T> insertarAlFinal(Node<T> head, T valor) {
        Node<T> nuevo = new Node<>(valor);
        if (head == null) return nuevo;
        Node<T> actual = head;
        while (actual.next != null) actual = actual.next;
        actual.next = nuevo;
        return head;
    }

    public static void main(String[] args) {
        Node<Integer> lista = null;
        lista = insertarAlFinal(lista, 10);
        lista = insertarAlFinal(lista, 20);
        lista = insertarAlFinal(lista, 30);

        Node<Integer> actual = lista;
        while (actual != null) {
            System.out.print(actual.data + " ");
            actual = actual.next;
        }
    }
}