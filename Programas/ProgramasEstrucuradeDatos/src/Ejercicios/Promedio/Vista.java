package Ejercicios.Promedio;

import javax.swing.JOptionPane;

public class Vista {
    // Pedir número entero
    public int pedirEntero(String mensaje) {
        return Integer.parseInt(JOptionPane.showInputDialog(mensaje));
    }

    // Pedir número decimal
    public double pedirDouble(String mensaje) {
        return Double.parseDouble(JOptionPane.showInputDialog(mensaje));
    }

    // Mostrar mensaje
    public void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(null, mensaje);
    }
}