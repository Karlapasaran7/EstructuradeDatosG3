package Ejercicios.vectores;

import javax.swing.JOptionPane;

public class Operaciones {
    public static void main(String[] args) {
        EntradaSalida io = new EntradaSalida();
        VectorOperaciones operaciones = new VectorOperaciones();

        int n = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el tamaño de los vectores:"));

        int[] vectorA = io.leerVector("A", n);
        int[] vectorB = io.leerVector("B", n);

        int[] suma = operaciones.sumar(vectorA, vectorB);
        int[] multiplicacion = operaciones.multiplicar(vectorA, vectorB);
        double[] division = operaciones.dividir(vectorA, vectorB);
        double[] potencia = operaciones.potencia(vectorA, vectorB);

        io.mostrarVector("Vector Suma:", suma);
        io.mostrarVector("Vector Multiplicación:", multiplicacion);
        io.mostrarVector("Vector División:", division);
        io.mostrarVector("Vector Potencia:", potencia);
    }
}
