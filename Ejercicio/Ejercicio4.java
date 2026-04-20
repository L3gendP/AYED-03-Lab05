package Ejercicio;

public class Ejercicio4 {
    static class Node<T> {
        T data;
        Node<T> next;
        Node(T data) { this.data = data; }
    }

    public static <T> int contarNodos(Node<T> head) {
        int count = 0;
        while (head != null) { count++; head = head.next; }
        return count;
    }

    public static void main(String[] args) {
        Node<String> lista = new Node<>("A");
        lista.next = new Node<>("B");
        lista.next.next = new Node<>("C");

        System.out.println("Total nodos: " + contarNodos(lista));
    }
}