package Arreglos;

import javax.swing.*;

import mx.edu.utttt.poo.Alumno;

public class AlumnoVector {
    public static void main(String[] args) {
        int tamanio = 0;
        tamanio = obtenerTamanio();
        mx.edu.utttt.poo.Alumno alumnos[] = new mx.edu.utttt.poo.Alumno[tamanio];


    }

    public static int obtenerTamanio() {
        return Integer.parseInt
                (JOptionPane.showInputDialog("Introduce el numero de Alumnos a registrar"));

    }

    public static String menu() {
        return "============MENU PRINCIPAL==========\n" +
                "1)Llenar arreglo\n" +
                "2)Imprimir arreglo\n" +
                "3)Salir\n" +
                "Elegir opcion";

    }

    public static void operaciones(Alumno[] alumnos) {
        String opcion = "";
        boolean sentinel = true;
        do {
            opcion = JOptionPane.showInputDialog(menu());
            switch (opcion) {
                case "1":
                    //Llenar Arreglo
                    break;
                case "2":
                    //Imprimir arreglo
                    break;
                case "3":
                    //Salir
                    JOptionPane.showInputDialog(null, "Bye");
                    sentinel = false;
                    break;
                default:
                    JOptionPane.showInputDialog(null, "Opción no valida");
            }//Cierra el switch
        } while (sentinel);
    }

    public static void llenarArreglo(Alumno[] alumnos) {
        int i = 0;
        while (i < alumnos.length) {
            Alumno alumno = new Alumno();
            alumno.setNombre(JOptionPane.showInputDialog("Introduce el nombre del Alumno [ " + i + " ]"));
            alumno.setEdad(Integer.parseInt(JOptionPane.showInputDialog("Introduce la Edad del Alumno [ " + i + " ]")));
            alumno.setSexo(JOptionPane.showInputDialog("Introduce la Edad del Alumno[ " + i + " ]").charAt(0));
            boolean activo = JOptionPane.showInputDialog("Introduce el estatus Alumno [ " + i + " ] Activo/Inactivo")
                    .equalsIgnoreCase("Activo") ? true : false;

            alumno.setActivo(activo);
            alumno.setPromedio(Double.parseDouble(
                    JOptionPane.showInputDialog("Introduce la edad del Alumno [ " + i + " ]")));

            alumnos[i] = alumno;
            i++;
        }
    }
}
