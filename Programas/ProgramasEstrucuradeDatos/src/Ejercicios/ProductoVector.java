package Ejercicios;

import javax.swing.*;

public class ProductoVector {
    //Variable de instancia
    private Producto[] productos;
    private final int TAMANIO = 3;

    public ProductoVector() {
        productos = new Producto[TAMANIO];

    }

    public ProductoVector(int tamanio) {
        if (tamanio >= 0) {
            productos = new Producto[tamanio];
        } else {
            productos = new Producto[TAMANIO];
        }
    }
    public void agregarProducto(Producto producto){
        if(estaLleno()) {
            JOptionPane.showInputDialog(null,
                    "El arreglo está lleno no se pueden agregar más productos");
        } else {
            this.productos[obtenerPosicion()]= producto;
            JOptionPane.showInputDialog(null, "Se inserto el producto");
        }
    }

    public boolean estaLleno (){
        boolean sentinel =true;
        for(Producto producto: this.productos){
            if(producto== null){
                sentinel= false;
                break;
            }
        }
        return  sentinel;
    }

    private int obtenerPosicion(){
        int posocion=0;
        for(int i=0; i<=this.productos.length; i++){
            if (this.productos[i] == null){
                posocion=i;
                break;
            }
        }
        return posocion;
    }
    public String imprimir () {
        String salida = "Lista de productos";
        if (productos[0] != null){
            for (int i = 0; i < productos.length; i++) {
                if(productos[i]!=null) {
                    salida += "Nombre" + productos[i].getNombre() +
                            "\n Precio: " + productos[i].getPrecio() +
                            "\nExistencia: " + productos[i].getExistencia() +
                            "\n Importe Inventario: "
                            + productos[i].getPrecio() * productos[i].getExistencia()
                            + "\n";
                }
                }
            }
        return salida;
    }

}