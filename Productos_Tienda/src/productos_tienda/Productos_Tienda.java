/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package productos_tienda;
import java.util.ArrayList; // 1. Importamos la colección
import java.util.Scanner;
/**
 *
 * @author PC
 */
public class Productos_Tienda {

    /**
     * @param args the command line arguments
     */
   public static void main(String[] args) {
        // --- 1. CREACIÓN ---
        // Creamos una lista para almacenar nombres de productos de una tienda
        ArrayList<String> listaProductos = new ArrayList<>();
        
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n  MINI-SISTEMA DE TIENDA  ");
            System.out.println("1. Agregar producto");
            System.out.println("2. Mostrar inventario");
            System.out.println("3. Buscar producto");
            System.out.println("4. Eliminar producto");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = sc.nextInt();
            sc.nextLine(); // Limpiar el salto de linea

            switch (opcion) {
                case 1:
                    // --- 2. DATOS ---
                    System.out.print("Ingrese el nombre del producto: ");
                    String nuevoProducto = sc.nextLine();
                    listaProductos.add(nuevoProducto); // Método add
                    System.out.println("Producto añadido con exito.");
                    break;

                case 2:
                    // --- 3. ALMACENADA ---
                    System.out.println("\n--- LISTA DE PRODUCTOS ---");
                    if (listaProductos.isEmpty()) {
                        System.out.println("El inventario esta vacio.");
                    } else {
                        // Recorremos la lista con un for-each
                        for (String prod : listaProductos) {
                            System.out.println("- " + prod);
                        }
                    }
                    break;

                case 3:
                    // --- 4. BUSCAR ---
                    System.out.print("Producto a buscar: ");
                    String buscar = sc.nextLine();
                    if (listaProductos.contains(buscar)) {
                        System.out.println("El producto '" + buscar + "' sI estA en stock.");
                    } else {
                        System.out.println("Producto no encontrado.");
                    }
                    break;

                case 4:
                    // --- 4. ELIMINAR ---
                    System.out.print("Nombre del producto a eliminar: ");
                    String eliminar = sc.nextLine();
                    if (listaProductos.remove(eliminar)) {
                        System.out.println("Producto eliminado.");
                    } else {
                        System.out.println("No se pudo eliminar (no existe).");
                    }
                    break;
            }
        } while (opcion != 5);

        System.out.println("Saliendo del programa...");
    }
}
