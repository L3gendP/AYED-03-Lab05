package Ejercicio;

public class Ejercicio6 {

    static class Node<T> {
        T data;
        Node<T> next;

        Node(T data) {
            this.data = data;
            this.next = null;
        }
    }

    public static <T> Node<T> concatenarListas(Node<T> l1, Node<T> l2) {
        Node<T> dummy = new Node<>(null);
        Node<T> actual = dummy;
        while (l1 != null) {
            actual.next = new Node<>(l1.data);
            actual = actual.next;
            l1 = l1.next;
        }
        while (l2 != null) {
            actual.next = new Node<>(l2.data);
            actual = actual.next;
            l2 = l2.next;
        }
        return dummy.next;
    }

    public static void main(String[] args) {
        Node<Integer> lista1 = new Node<>(1);
        lista1.next = new Node<>(2);
        lista1.next.next = new Node<>(3);

        Node<Integer> lista2 = new Node<>(4);
        lista2.next = new Node<>(5);
        lista2.next.next = new Node<>(6);

        Node<Integer> resultado = concatenarListas(lista1, lista2);

        Node<Integer> actual = resultado;
        while (actual != null) {
            System.out.print(actual.data + " -> ");
            actual = actual.next;
        }
        System.out.println("null");
    }
}