package Ejercicios;

import javax.swing.*;

public class TestProductoVector {

    public static void main(String[] args) {
        iniciar();
    }
    public static void iniciar (){
        int tamanio = Integer.parseInt(JOptionPane.showInputDialog("Introduce el número de productos"));
        boolean sentinel= true;
        String opcion="";
        ProductoVector pv= new ProductoVector(tamanio);

        do{
            opcion =JOptionPane.showInputDialog(obtenerMenu());
            switch (opcion){
                case "1":
                    //  Insertar el producto
                     if (pv.estaLleno()){
                         JOptionPane.showInputDialog(null,
                                 "Ya no hay espacio para insertar un nuevo producto");
                     }else{
                         pv.agregarProducto(llenarProducto());
                     }
                    break;
                case "2":
                    //Eliminar el producto
                    break;
                case "3":
                    //Modificar producto
                    break;
                case "4":
                    // Buscar producto
                break;
                case "5":
                    //Imprimir
                    JOptionPane.showInputDialog(null,
                            pv.imprimir());
                    break;
                case "6":
                    //Salir
                    sentinel = false;
                    JOptionPane.showInputDialog("Hasta pronto");
                default:JOptionPane.showInputDialog
                        (null, "Opción no valida");
            }
        }while(sentinel);
    }
    public static String obtenerMenu(){
        return "Menu priencipal\n" +
            "1) Insertar producto"+
            "\n 2)Eliminar Producto"+
                "\n 3)Modificar Producto" +
                "\n 4) Buscar Producto" +
                "\n 5) Imprimir productos" +
                "\n 6) Salir" +
                "\n Elegir Opción";
    }
    public static Producto llenarProducto(){
     String nombre= JOptionPane.showInputDialog("Introduce el nombre del producto");
     double precio= Double.parseDouble(JOptionPane.showInputDialog("Introduce el precio"));
     int existencia= Integer.parseInt(JOptionPane.showInputDialog("Introduce la existencia del producto"));
     Producto p1= new Producto();
     p1.setNombre(nombre);
     p1.setPrecio(precio);
     p1.setExistencia(existencia);
     return p1;

    }
}

