

package EstructurasLineales;

import java.util.Stack;

public class DemoPila {
    public static void main(String[] args) {
        // Crear la pila (usa una lista dinámica internamente)
        Stack<Integer> pila = new Stack<>();

        System.out.println("=== DEMO PILA ===");

        // Insertar elementos (Push)
        pila.push(5);
        pila.push(15);
        pila.push(25);
        pila.push(35);

        System.out.println("Pila después de insertar: " + pila);

        // Ver el elemento del tope (Peek)
        System.out.println("Elemento en el tope: " + pila.peek());

        // Eliminar el elemento del tope (Pop)
        int eliminado = pila.pop();
        System.out.println("Elemento eliminado: " + eliminado);
        System.out.println("Pila después de eliminar: " + pila);

        // Mostrar contenido de la pila de arriba hacia abajo
        System.out.println("\nContenido actual de la pila:");
        for (int i = pila.size() - 1; i >= 0; i--) {
            System.out.println(pila.get(i));
        }

        // Verificar si la pila está vacía
        if (pila.isEmpty()) {
            System.out.println("\nLa pila está vacía.");
        } else {
            System.out.println("\nLa pila contiene " + pila.size() + " elementos.");
        }
    }
}
