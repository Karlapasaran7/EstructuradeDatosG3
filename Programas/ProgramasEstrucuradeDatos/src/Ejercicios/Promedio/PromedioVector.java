package Ejercicios.Promedio;

public class PromedioVector {
    private double[] valores;
    private double promedio;

    // Constructor
    public PromedioVector(int n) {
        this.valores = new double[n];
    }

    // Setter para llenar valores
    public void setValor(int index, double valor) {
        if (index >= 0 && index < valores.length) {
            valores[index] = valor;
        }
    }

    // Calcular promedio
    public void calcularPromedio() {
        double suma = 0;
        for (double v : valores) {
            suma += v;
        }
        promedio = suma / valores.length;
    }

    // Getter promedio
    public double getPromedio() {
        return promedio;
    }

    // Contar valores mayores que el promedio
    public int contarMayores() {
        int contador = 0;
        for (double v : valores) {
            if (v > promedio) {
                contador++;
            }
        }
        return contador;
    }

    // Obtener lista de mayores que el promedio
    public String obtenerMayores() {
        StringBuilder sb = new StringBuilder();
        for (double v : valores) {
            if (v > promedio) {
                sb.append(v).append("\n");
            }
        }
        return sb.toString();
    }
}