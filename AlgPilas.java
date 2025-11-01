/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pilas;

import java.util.Stack;
import javax.swing.JOptionPane;

public class AlgPilas {
    public static void main(String[] args) {
        Stack<Integer> pila = new Stack<>();
        byte op = 0;

        while (op != 4) {
            op = Byte.parseByte(JOptionPane.showInputDialog("""
                    ===== MENÚ PILA (con Listas) =====
                    1. Insertar (Push)
                    2. Eliminar (Pop)
                    3. Mostrar pila
                    4. Salir
                    Digite una opción:
                    """));

            switch (op) {
                case 1 -> { // Insertar
                    int valor = Integer.parseInt(JOptionPane.showInputDialog("Digite el valor a insertar:"));
                    pila.push(valor);
                    JOptionPane.showMessageDialog(null, "Elemento " + valor + " insertado correctamente.");
                }
                case 2 -> { // Eliminar
                    if (pila.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Underflow: la pila está vacía.");
                    } else {
                        int eliminado = pila.pop();
                        JOptionPane.showMessageDialog(null, "Elemento eliminado: " + eliminado);
                    }
                }
                case 3 -> { // Mostrar
                    if (pila.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "La pila está vacía.");
                    } else {
                        StringBuilder salida = new StringBuilder("Contenido de la pila (de arriba hacia abajo):\n");
                        for (int i = pila.size() - 1; i >= 0; i--) {
                            salida.append(pila.get(i)).append("\n");
                        }
                        JOptionPane.showMessageDialog(null, salida.toString());
                    }
                }
                case 4 -> JOptionPane.showMessageDialog(null, "Gracias por usar el programa.");
                default -> JOptionPane.showMessageDialog(null, "Opción no válida. Intente nuevamente.");
            }
        }
    }
}