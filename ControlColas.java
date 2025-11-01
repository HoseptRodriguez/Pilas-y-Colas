/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

package Colas;

import java.util.LinkedList;
import java.util.Queue;
import javax.swing.JOptionPane;

public class ControlColas {
    public static void main(String[] args) {
        Queue<Integer> cola = new LinkedList<>();
        byte opcion = 0;

        while (opcion != 4) {
            opcion = Byte.parseByte(JOptionPane.showInputDialog(
                    "===== MENÚ COLA (con Listas) =====\n"
                    + "1. Insertar elemento\n"
                    + "2. Eliminar elemento\n"
                    + "3. Mostrar cola\n"
                    + "4. Salir\n"
                    + "Seleccione una opción:"));

            switch (opcion) {
                case 1:
                    // Insertar elemento al final de la cola
                    int valor = Integer.parseInt(JOptionPane.showInputDialog("Digite el valor a insertar:"));
                    cola.add(valor);
                    JOptionPane.showMessageDialog(null, "Elemento " + valor + " insertado correctamente.");
                    break;

                case 2:
                    // Eliminar el elemento del frente
                    if (cola.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "La cola está vacía. No hay elementos para eliminar.");
                    } else {
                        int eliminado = cola.remove();
                        JOptionPane.showMessageDialog(null, "Elemento eliminado: " + eliminado);
                    }
                    break;

                case 3:
                    // Mostrar el contenido de la cola
                    if (cola.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "La cola está vacía.");
                    } else {
                        JOptionPane.showMessageDialog(null, "Elementos en la cola:\n" + cola);
                    }
                    break;

                case 4:
                    JOptionPane.showMessageDialog(null, "Programa finalizado.");
                    break;

                default:
                    JOptionPane.showMessageDialog(null, "Opción no válida. Intente nuevamente.");
            }
        }
    }
}

