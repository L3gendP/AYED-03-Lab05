package Actividad;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        System.out.println("========================================");
        System.out.println("       GESTOR DE TAREAS GENÉRICO        ");
        System.out.println("========================================\n");

        // 1. Crear instancia del gestor
        GestorDeTareas<Tarea> gestor = new GestorDeTareas<>();

        // 2. Agregar tareas
        gestor.agregarTarea(new Tarea("Diseñar base de datos", 3));
        gestor.agregarTarea(new Tarea("Implementar login", 5));
        gestor.agregarTarea(new Tarea("Crear reportes", 1));
        gestor.agregarTarea(new Tarea("Revisar errores", 4));
        gestor.agregarTarea(new Tarea("Documentar código", 2));

        System.out.println(">> Tareas agregadas (" + gestor.contarTareas() + " en total):");
        gestor.imprimirTareas();

        // 3. Eliminar una tarea
        Tarea aEliminar = new Tarea("Crear reportes", 1);
        boolean eliminada = gestor.eliminarTarea(aEliminar);
        System.out.println("\n>> Eliminar '" + aEliminar.getNombre() + "': "
                + (eliminada ? "Eliminada correctamente" : "No encontrada"));

        // 4. Imprimir tareas actuales
        System.out.println("\n>> Tareas actuales (" + gestor.contarTareas() + " en total):");
        gestor.imprimirTareas();

        // 5. Verificar si una tarea existe
        Tarea aBuscar = new Tarea("Implementar login", 5);
        System.out.println("\n>> ¿Existe '" + aBuscar.getNombre() + "'? "
                + (gestor.contieneTarea(aBuscar) ? "Sí" : "No"));

        // Tarea más prioritaria
        Tarea prioritaria = gestor.obtenerTareaMasPrioritaria();
        System.out.println(">> Tarea más prioritaria: " + prioritaria);

        // 6. Invertir la lista
        gestor.invertirTareas();
        System.out.println("\n>> Tareas después de invertir:");
        gestor.imprimirTareas();

        // 7. Transferir primera tarea a ListaGenerica de completadas
        ListaGenerica<Tarea> completadas = new ListaGenerica<>();
        Tarea transferida = gestor.transferirPrimera(completadas);
        System.out.println("\n>> Tarea transferida a completadas: " + transferida);

        // 8. Mostrar ambas listas
        System.out.println("\n>> Tareas pendientes (" + gestor.contarTareas() + "):");
        gestor.imprimirTareas();

        System.out.println("\n>> Tareas completadas (" + completadas.size() + "):");
        completadas.imprimir();

        System.out.println("\n========================================");
        System.out.println("           FIN DEL PROGRAMA             ");
        System.out.println("========================================");
    }
}
