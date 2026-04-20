package Actividad;

import java.util.ArrayList;
import java.util.List;

public class GestorDeTareas<T> {

    private Node<T> head;

    public GestorDeTareas() {
        this.head = null;
    }

    public void agregarTarea(T tarea) {
        Node<T> nuevo = new Node<>(tarea);
        if (head == null) {
            head = nuevo;
        } else {
            Node<T> actual = head;
            while (actual.next != null) {
                actual = actual.next;
            }
            actual.next = nuevo;
        }
    }

    public boolean eliminarTarea(T tarea) {
        if (head == null) return false;

        if (head.data.equals(tarea)) {
            head = head.next;
            return true;
        }

        Node<T> actual = head;
        while (actual.next != null) {
            if (actual.next.data.equals(tarea)) {
                actual.next = actual.next.next;
                return true;
            }
            actual = actual.next;
        }
        return false;
    }

    public boolean contieneTarea(T tarea) {
        Node<T> actual = head;
        while (actual != null) {
            if (actual.data.equals(tarea)) return true;
            actual = actual.next;
        }
        return false;
    }

    public void imprimirTareas() {
        if (head == null) {
            System.out.println("  [Lista vacía]");
            return;
        }
        Node<T> actual = head;
        int i = 1;
        while (actual != null) {
            System.out.println("  " + i + ". " + actual.data);
            actual = actual.next;
            i++;
        }
    }

    public int contarTareas() {
        int count = 0;
        Node<T> actual = head;
        while (actual != null) {
            count++;
            actual = actual.next;
        }
        return count;
    }

    @SuppressWarnings("unchecked")
    public T obtenerTareaMasPrioritaria() {
        if (head == null) return null;
        T mayor = head.data;
        Node<T> actual = head.next;
        while (actual != null) {
            if (((Comparable<T>) actual.data).compareTo(mayor) > 0) {
                mayor = actual.data;
            }
            actual = actual.next;
        }
        return mayor;
    }

    public void invertirTareas() {
        Node<T> prev = null;
        Node<T> actual = head;
        Node<T> siguiente = null;
        while (actual != null) {
            siguiente = actual.next;
            actual.next = prev;
            prev = actual;
            actual = siguiente;
        }
        head = prev;
    }

    public T transferirPrimera(ListaGenerica<T> completadas) {
        if (head == null) return null;
        T tarea = head.data;
        head = head.next;
        completadas.agregar(tarea);
        return tarea;
    }
}