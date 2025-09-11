package apestructuradatos;

public class Menus {
    public static String obtenerMenuPrincipal(){
        String menu= "===== MENÚ PRINCIPAL ===== " +
                                      "\n1) Arreglos"+
                                      "\n2) Recursividad"+
                                      "\n3) Listas Enlazadas"+
                                      "\n4) Pilas y Colas" +
                                      "\n5) Arboles binarios"+
                                      "\n6) Salir" +
                                       "\n Elegir opción: ";
        return menu;
    }
    public static String obtenerMenuArreglo(){
        return "===== MENÚ ARREGLOS =====\n" +
                "1) Vectores\n" +
                "2) Matrices \n" +
                "3) Regresar \n" +
                "Elegir opcion: ";

    }
}
