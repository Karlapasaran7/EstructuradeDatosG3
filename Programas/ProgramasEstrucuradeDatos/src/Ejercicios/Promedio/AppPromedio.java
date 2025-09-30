package Ejercicios.Promedio;

public class AppPromedio {
    public static void main(String[] args) {
        Vista vista = new Vista();

        // Pedir cantidad de valores
        int n = vista.pedirEntero("Ingrese la cantidad de valores:");
        PromedioVector pv = new PromedioVector(n);

        // Llenar el vector
        for (int i = 0; i < n; i++) {
            double valor = vista.pedirDouble("Ingrese el valor " + (i + 1) + ":");
            pv.setValor(i, valor);
        }

        // Calcular promedio
        pv.calcularPromedio();

        // Mostrar resultados
        String resultados = "=== RESULTADOS ===\n";
        resultados += "Promedio: " + pv.getPromedio() + "\n";
        resultados += "Cantidad de valores mayores que el promedio: " + pv.contarMayores() + "\n";
        resultados += "Valores mayores que el promedio:\n" + pv.obtenerMayores();

        vista.mostrarMensaje(resultados);
}
}
