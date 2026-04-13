/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author davi2
 */
import java.io.*;
import java.util.*;

/**
 * Clase GenerateInfoFiles
 * Se encarga de generar archivos de prueba pseudoaleatorios:
 * - productos.csv
 * - vendedores.csv
 * - archivos de ventas individuales por vendedor
 */
public class GenerateInfoFiles {

    /**
     * Método principal para generar los archivos de prueba.
     * @param args no se utilizan
     */
    public static void main(String[] args) {
        try {
            createProductsFile(5);          // Genera 5 productos
            createSalesManInfoFile(3);      // Genera 3 vendedores
            createSalesMenFiles(3, 5);      // Genera archivos de ventas para cada vendedor
            System.out.println("Archivos de prueba generados exitosamente!");
        } catch (Exception e) {
            System.err.println("ERROR al generar archivos: " + e.getMessage());
        }
    }

    /**
     * Genera un archivo de productos con IDs, nombres y precios.
     * @param productsCount número de productos a generar
     * @throws Exception si ocurre un error de escritura
     */
    public static void createProductsFile(int productsCount) throws Exception {
        try (PrintWriter writer = new PrintWriter("productos.csv", "UTF-8")) {
            writer.println("ID;Nombre;Precio");
            for (int i = 1; i <= productsCount; i++) {
                writer.println(i + ";Producto" + i + ";" + (1000 * i));
            }
        }
    }

    /**
     * Genera un archivo de información de vendedores.
     * @param salesmanCount número de vendedores a generar
     * @throws Exception si ocurre un error de escritura
     */
    public static void createSalesManInfoFile(int salesmanCount) throws Exception {
        try (PrintWriter writer = new PrintWriter("vendedores.csv", "UTF-8")) {
            writer.println("TipoDoc;ID;Nombre;Apellido");
            for (int i = 1; i <= salesmanCount; i++) {
                writer.println("TI;" + (1000 + i) + ";Vendedor" + i + ";Apellido" + i);
            }
        }
    }

    /**
     * Genera archivos de ventas individuales para cada vendedor.
     * @param salesmanCount número de vendedores
     * @param productsCount número de productos disponibles
     * @throws Exception si ocurre un error de escritura
     */
    public static void createSalesMenFiles(int salesmanCount, int productsCount) throws Exception {
        Random rand = new Random();
        for (int i = 1; i <= salesmanCount; i++) {
            try (PrintWriter writer = new PrintWriter("vendedor_" + (1000 + i) + ".csv", "UTF-8")) {
                writer.println("TipoDoc;ID");
                writer.println("TI;" + (1000 + i));
                writer.println("ProductoID;Cantidad");
                for (int j = 1; j <= productsCount; j++) {
                    int cantidad = rand.nextInt(10); // ventas aleatorias
                    writer.println(j + ";" + cantidad);
                }
            }
        }
    }
}




