package Ejercicio;

public class Ejercicio5 {

    static class Node<T> {
        T data;
        Node<T> next;

        Node(T data) {
            this.data = data;
            this.next = null;
        }
    }

    public static <T> boolean sonIguales(Node<T> a, Node<T> b) {
        while (a != null && b != null) {
            if (!a.data.equals(b.data)) return false;
            a = a.next;
            b = b.next;
        }
        return a == null && b == null;
    }

    public static void main(String[] args) {
        Node<Integer> lista1 = new Node<>(1);
        lista1.next = new Node<>(2);
        lista1.next.next = new Node<>(3);

        Node<Integer> lista2 = new Node<>(1);
        lista2.next = new Node<>(2);
        lista2.next.next = new Node<>(3);

        Node<Integer> lista3 = new Node<>(1);
        lista3.next = new Node<>(9);
        lista3.next.next = new Node<>(3);

        System.out.println("Lista1 y Lista2 son iguales: " + sonIguales(lista1, lista2));
        System.out.println("Lista1 y Lista3 son iguales: " + sonIguales(lista1, lista3));
    }
}