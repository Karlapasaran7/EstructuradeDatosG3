package apestructuradatos;
import javax.swing.JOptionPane;
public class App {
    public static void main(String[] args) {
        iniciar();
    }
    public static void iniciar(){

        String opcion = "";
        boolean sentinel = true;

        do {
            opcion = JOptionPane.showInputDialog(Menus.obtenerMenuPrincipal());
            switch (opcion) {
                case "1":
                    arreglos();
                    break;
                case "2":
                    JOptionPane.showInputDialog(null, "Opción 2");
                    break;
                case "3":
                    JOptionPane.showInputDialog(null, "Opción 3");
                    break;
                case "4":
                    JOptionPane.showInputDialog(null, "Opción 4");
                    break;
                case "5":
                    JOptionPane.showInputDialog(null, "Opción 5");
                    break;
                case "6":
                    JOptionPane.showInputDialog(null, "I'LL BE BACK");
                    break;
                default:
                    JOptionPane.showInputDialog("Opción erronea");
            }
            }while(sentinel);
    }
    public static void arreglos(){
        String opcion ="";
        boolean sentinel =true;
        do {
            opcion = JOptionPane.showInputDialog(Menus.obtenerMenuArreglo());
            switch (opcion) {
                case "1":
                    JOptionPane.showInputDialog(null, "Vectores");
                    break;
                case "2":
                    JOptionPane.showInputDialog(null, "Matricess");
                    break;
                case "3":
                    JOptionPane.showInputDialog(null, "Gracias por utilizar los arreglos ");
                    sentinel =false;
                    break;
                default:
                    JOptionPane.showInputDialog(null, "Opcion invalida");
            }
        }while(sentinel);
    }
}
