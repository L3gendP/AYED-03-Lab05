package Actividad;

public class Tarea implements Comparable<Tarea> {
    private String nombre;
    private int prioridad;

    public Tarea(String nombre, int prioridad) {
        this.nombre = nombre;
        this.prioridad = prioridad;
    }

    public String getNombre() {
    	return nombre;
    }
    public int getPrioridad() {
    	return prioridad;
    }

    @Override
    public int compareTo(Tarea otra) {
        return Integer.compare(this.prioridad, otra.prioridad);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Tarea)) return false;
        Tarea otra = (Tarea) obj;
        return this.nombre.equals(otra.nombre) && this.prioridad == otra.prioridad;
    }

    @Override
    public String toString() {
        return "Tarea{nombre='" + nombre + "', prioridad=" + prioridad + "}";
    }
}