/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tarea.semana.pkg15;

/**
 *
 * @author GF65
 */
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class TareaSemana15 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
     HashMap<String, Double> inventario = new HashMap<>();
     inventario.put("Laptop", 900.00);
     inventario.put("Mouse", 10.00);
     inventario.put("Teclado", 50.00);
     inventario.put("Monitor", 2500.00);
     HashSet<String> categorias = new HashSet<>();
     categorias.add("Electronica");
     categorias.add("Perifericos");
     categorias.add("Computacion");
     ArrayList<String> ventasRealizadas = new ArrayList<>();
     System.out.println("--- BIENVENIDO A LA TIENDA TECNOLOGY ---");
     System.out.println("Categorias:" + categorias);
     System.out.println("/nCatalogo de Productos:");
     for (String producto : inventario.keySet()) {
         System.out.println("- " + producto + ": $" + inventario.get(producto));
     System.out.println("/n--- Procesando ventas ---");
     String[] compras = {"Laptos", "Mouse", "Camara"};
     for (String item : compras) {
     if (inventario.containsKey(item)) {    
         ventasRealizadas.add(item);
         System.out.println("✔ Venta exitosa: " + item + "por $" + inventario.get(item));
     } else {
         System.out.println("X Los sentimos, " + item + "no esta en el inventario");
         
     }
     }
     System.out.println("/n--- Resumen del Dia ---");
     System.out.println("Total productos vendidos" + ventasRealizadas.size());
     System.out.println("Lista de ventas: " + ventasRealizadas);
     }
   
            }
    
}
