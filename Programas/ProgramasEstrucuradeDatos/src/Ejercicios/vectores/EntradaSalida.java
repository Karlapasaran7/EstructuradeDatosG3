package Ejercicios.vectores;

import javax.swing.JOptionPane;

public class EntradaSalida {

    // Método para leer un vector de tamaño n
    public int[] leerVector(String nombre, int n) {
        int[] vector = new int[n];
        for(int i=0; i<n; i++){
            vector[i] = Integer.parseInt(JOptionPane.showInputDialog("Ingresa el elemento " + (i+1) + " del vector " + nombre + ":"));
        }
        return vector;
    }

    // Método para mostrar un vector
    public void mostrarVector(String mensaje, int[] vector){
        StringBuilder sb = new StringBuilder();
        for(int i=0; i<vector.length; i++){
            sb.append(vector[i]).append(" ");
        }
        JOptionPane.showMessageDialog(null, mensaje + "\n" + sb.toString());
    }

    // Método para mostrar un vector double
    public void mostrarVector(String mensaje, double[] vector){
        StringBuilder sb = new StringBuilder();
        for(int i=0; i<vector.length; i++){
            sb.append(vector[i]).append(" ");
        }
        JOptionPane.showMessageDialog(null, mensaje + "\n" + sb.toString());
    }
}