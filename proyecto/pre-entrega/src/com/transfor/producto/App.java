package com.transfor.producto;

import java.util.Scanner;

import com.transfor.producto.menu.MenuCategorias;
import com.transfor.producto.menu.MenuProductos;
import com.transfor.producto.model.Categoria;
import com.transfor.producto.model.Producto;
import com.transfor.producto.repository.Repositorio;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Repositorio<Producto> repositorioProductos = new Repositorio<>();
        Repositorio<Categoria> repositorioCategorias = new Repositorio<>();
  
        MenuProductos menuProductos = new MenuProductos(scanner, repositorioProductos, repositorioCategorias);
        MenuCategorias menuCategorias = new MenuCategorias(scanner, repositorioCategorias, repositorioProductos);

        int opcion;
        do {
            System.out.println("\n==================================================");
            System.out.println(" SISTEMA DE GESTION - TRANSFOR ");
            System.out.println("==================================================");
            System.out.println("1 - Menú de productos");
            System.out.println("2 - Menú de categorías");
            System.out.println("0 - Salir");
            System.out.println("==================================================");

            opcion = leerEntero(scanner, "Ingrese una opción: ");

            switch (opcion) {
                case 1:
                    menuProductos.ejecutar();
                    break;
                case 2:
                    menuCategorias.ejecutar();
                    break;
                case 0:
                    System.out.println("\nSaliendo del sistema. ¡Hasta luego!");
                    break;
                default:
                    System.out.println("\nError: la opción ingresada no es válida");
            }

        } while (opcion != 0);

        scanner.close();
    }

    // método leer entero con validación
    public static int leerEntero(Scanner scanner, String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Error: debe ingresar un número entero válido");
            }
        }
    }
}
