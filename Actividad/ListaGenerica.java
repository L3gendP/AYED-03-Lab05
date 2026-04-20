package Actividad;

public class ListaGenerica<T> {

    private Node<T> head;

    public ListaGenerica() {
        this.head = null;
    }

    public void agregar(T dato) {
        Node<T> nuevo = new Node<>(dato);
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

    public boolean estaVacia() {
        return head == null;
    }

    public int size() {
        int count = 0;
        Node<T> actual = head;
        while (actual != null) {
            count++;
            actual = actual.next;
        }
        return count;
    }

    public void imprimir() {
        if (head == null) {
            System.out.println("  [Lista vacía]");
            return;
        }
        Node<T> actual = head;
        int i = 1;
        while (actual != null) {
            System.out.println("  ✓ " + i + ". " + actual.data);
            actual = actual.next;
            i++;
        }
    }
}
