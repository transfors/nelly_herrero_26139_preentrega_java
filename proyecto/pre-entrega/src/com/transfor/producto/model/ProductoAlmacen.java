package com.transfor.producto.model;

public class ProductoAlmacen extends Producto {

    private int diasParaVencimiento;

    // constructor
    public ProductoAlmacen(int codigo, String nombre, double precio, Categoria categoria, int diasParaVencimiento) {
        super(codigo, nombre, precio, categoria);
        this.diasParaVencimiento = diasParaVencimiento;
    }

    //getters y setters
    public int getDiasParaVencimiento() {
        return diasParaVencimiento;
    }

    public void setDiasParaVencimiento(int diasParaVencimiento) {
        this.diasParaVencimiento = diasParaVencimiento;
    }

    @Override
    public String getTipoProducto() {
        return "Almacén";
    }

    @Override
    public String getDetalleEspecifico() {
        return "Días para vencimiento: " + diasParaVencimiento;
    }

    @Override
    public double calcularPrecioFinal() {
        if (diasParaVencimiento <= 3) {
            return getPrecio() * 0.80;
        }
        if (diasParaVencimiento <= 7) {
            return getPrecio() * 0.90;
        }
        return Math.round(getPrecio() * 100.0) / 100.0;
    }
}
