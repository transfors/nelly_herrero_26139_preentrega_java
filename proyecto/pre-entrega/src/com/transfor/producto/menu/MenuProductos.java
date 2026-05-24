package com.transfor.producto.menu;

import java.util.Scanner;

import com.transfor.producto.model.Producto;
import com.transfor.producto.model.ProductoAlmacen;
import com.transfor.producto.model.ProductoElectro;
import com.transfor.producto.model.Categoria;
import com.transfor.producto.repository.Repositorio;

public class MenuProductos extends Menu {

    private Repositorio<Producto> repositorioProductos;
    private Repositorio<Categoria> repositorioCategorias;

    public MenuProductos(
            Scanner scanner,
            Repositorio<Producto> repositorioProductos,
            Repositorio<Categoria> repositorioCategorias
    ) {
        super(scanner);
        this.repositorioProductos = repositorioProductos;
        this.repositorioCategorias = repositorioCategorias;
    }

    @Override
    public void mostrarMenu() {
        System.out.println("\n---------------- MENÚ DE PRODUCTOS ----------------");
        System.out.println("1 - Ingresar un producto");
        System.out.println("2 - Listar productos");
        System.out.println("3 - Consultar un producto");
        System.out.println("4 - Modificar un producto");
        System.out.println("5 - Eliminar un producto");
        System.out.println("0 - Volver");
        System.out.println("---------------------------------------------------");
    }

    @Override
    public void ejecutar() {
        int opcion;

        do {
            mostrarMenu();
            opcion = leerEntero("Ingrese una opción: ");

            switch (opcion) {
                case 1:
                    ingresarProducto();
                    break;
                case 2:
                    listarProductos();
                    break;
                case 3:
                    consultarProducto();
                    break;
                case 4:
                    modificarProducto();
                    break;
                case 5:
                    eliminarProducto();
                    break;
                case 0:
                    System.out.println("\nVolviendo al menú principal...");
                    break;
                default:
                    System.out.println("\nError: la opción ingresada no es válida");
            }

        } while (opcion != 0);
    }

    private void ingresarProducto() {
        System.out.println("\n--- INGRESAR PRODUCTO ---");

        if (repositorioCategorias.estaVacio()) {
            System.out.println("No es posible crear productos porque no hay categorías cargadas");
            return;
        }

        System.out.println("1 - Producto electrónico");
        System.out.println("2 - Producto alimenticio");

        int tipo;
        do {
            tipo = leerEntero("Seleccione el tipo de producto: ");
            if (tipo != 1 && tipo != 2) {
                System.out.println("Error: debe elegir 1 o 2");
            }
        } while (tipo != 1 && tipo != 2);

        int codigo = leerEnteroNoNegativo("Ingrese el código del producto: ");

        if (repositorioProductos.buscarPorCodigo(codigo) != null) {
            System.out.println("Error: ya existe un producto con ese código");
            return;
        }

        String nombre = leerTextoNoVacio("Ingrese el nombre del producto: ");
        double precio = leerDoubleNoNegativo("Ingrese el precio del producto: ");

        listarCategoriasInterno();
        Categoria categoria = pedirCategoriaExistente();

        Producto producto;

        if (tipo == 1) {
            int garantiaMeses = leerEnteroNoNegativo("Ingrese la garantía en meses: ");
            producto = new ProductoElectro(codigo, nombre, precio, categoria, garantiaMeses);
        } else {
            int diasParaVencimiento = leerEnteroNoNegativo("Ingrese los días para el vencimiento: ");
            producto = new ProductoAlmacen(codigo, nombre, precio, categoria, diasParaVencimiento);
        }

        repositorioProductos.agregar(producto);

        System.out.println("Producto ingresado correctamente");
        System.out.println(producto);
    }

    private void listarProductos() {
        System.out.println("\n--- LISTADO DE PRODUCTOS ---");

        if (repositorioProductos.estaVacio()) {
            System.out.println("No hay productos cargados");
            return;
        }

        for (Producto producto : repositorioProductos.listar()) {
            System.out.println(producto);
            System.out.println("Detalle específico: " + producto.getDetalleEspecifico());
            System.out.println("Precio final calculado: " + producto.calcularPrecioFinal());
            System.out.println("--------------------------------------------");
        }
    }

    private void consultarProducto() {
        System.out.println("\n--- CONSULTAR PRODUCTO ---");

        if (repositorioProductos.estaVacio()) {
            System.out.println("No hay productos cargados");
            return;
        }

        int codigo = leerEnteroNoNegativo("Ingrese el código del producto a consultar: ");

        Producto producto = repositorioProductos.buscarPorCodigo(codigo);

        if (producto == null) {
            System.out.println("El producto no existe");
            return;
        }

        System.out.println("Producto encontrado:");
        System.out.println(producto);
        System.out.println("Detalle específico: " + producto.getDetalleEspecifico());
        System.out.println("Precio final calculado: " + producto.calcularPrecioFinal());
    }

    private void modificarProducto() {
        System.out.println("\n--- MODIFICAR PRODUCTO ---");

        if (repositorioProductos.estaVacio()) {
            System.out.println("No hay productos cargados");
            return;
        }

        if (repositorioCategorias.estaVacio()) {
            System.out.println("No hay categorías cargadas");
            return;
        }

        int codigo = leerEnteroNoNegativo("Ingrese el código del producto a modificar: ");

        Producto producto = repositorioProductos.buscarPorCodigo(codigo);

        if (producto == null) {
            System.out.println("El producto no existe");
            return;
        }

        String nuevoNombre = leerTextoNoVacio("Ingrese el nuevo nombre del producto: ");
        double nuevoPrecio = leerDoubleNoNegativo("Ingrese el nuevo precio del producto: ");

        listarCategoriasInterno();
        Categoria nuevaCategoria = pedirCategoriaExistente();

        producto.setNombre(nuevoNombre);
        producto.setPrecio(nuevoPrecio);
        producto.setCategoria(nuevaCategoria);

        if (producto instanceof ProductoElectro) {
            ProductoElectro electro = (ProductoElectro) producto;
            int nuevaGarantia = leerEnteroNoNegativo("Ingrese la nueva garantía en meses: ");
            electro.setGarantiaMeses(nuevaGarantia);
        }

        if (producto instanceof ProductoAlmacen) {
            ProductoAlmacen alimenticio = (ProductoAlmacen) producto;
            int nuevosDias = leerEnteroNoNegativo("Ingrese los nuevos días para el vencimiento: ");
            alimenticio.setDiasParaVencimiento(nuevosDias);
        }

        System.out.println("Producto modificado correctamente");
    }

    private void eliminarProducto() {
        System.out.println("\n--- ELIMINAR PRODUCTO ---");

        if (repositorioProductos.estaVacio()) {
            System.out.println("No hay productos cargados");
            return;
        }

        int codigo = leerEnteroNoNegativo("Ingrese el código del producto a eliminar: ");

        Producto producto = repositorioProductos.buscarPorCodigo(codigo);

        if (producto == null) {
            System.out.println("El producto no existe");
            return;
        }

        repositorioProductos.eliminar(producto);
        System.out.println("Producto eliminado correctamente");
    }

    private void listarCategoriasInterno() {
        System.out.println("\n--- CATEGORÍAS DISPONIBLES ---");

        for (Categoria categoria : repositorioCategorias.listar()) {
            System.out.println(categoria);
        }
    }

    private Categoria pedirCategoriaExistente() {
        while (true) {
            int codigoCategoria = leerEnteroNoNegativo("Ingrese el código de la categoría: ");
            Categoria categoria = repositorioCategorias.buscarPorCodigo(codigoCategoria);

            if (categoria != null) {
                return categoria;
            }

            System.out.println("Error: la categoría no existe");
        }
    }
}
