package Ejercicios.vectores;

public class VectorOperaciones {

    // Suma de vectores
    public int[] sumar(int[] a, int[] b) {
        int n = a.length;
        int[] c = new int[n];
        for(int i=0; i<n; i++){
            c[i] = a[i] + b[i];
        }
        return c;
    }

    // Multiplicación de vectores
    public int[] multiplicar(int[] a, int[] b) {
        int n = a.length;
        int[] c = new int[n];
        for(int i=0; i<n; i++){
            c[i] = a[i] * b[i];
        }
        return c;
    }

    // División de vectores
    public double[] dividir(int[] a, int[] b) {
        int n = a.length;
        double[] c = new double[n];
        for(int i=0; i<n; i++){
            if(b[i] != 0){
                c[i] = (double)a[i] / b[i];
            } else {
                c[i] = Double.NaN; // Evita división entre 0
            }
        }
        return c;
    }

    // Potencia de vectores (a^b)
    public double[] potencia(int[] a, int[] b) {
        int n = a.length;
        double[] c = new double[n];
        for(int i=0; i<n; i++){
            c[i] = Math.pow(a[i], b[i]);
        }
        return c;
    }
}
