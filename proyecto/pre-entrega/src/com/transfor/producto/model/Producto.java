package com.transfor.producto.model;

import com.transfor.producto.interfaces.Calculable;
import com.transfor.producto.interfaces.Identificable;

public abstract class Producto implements Calculable, Identificable {

    private int codigo;
    private String nombre;
    private double precio;
    private Categoria categoria;

    // constructor
    public Producto(int codigo, String nombre, double precio, Categoria categoria) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.categoria = categoria;
    }

    // getters y setters
    @Override
    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public abstract String getTipoProducto();

    public abstract String getDetalleEspecifico();

    // método toString
    @Override
    public String toString() {
        return "Producto {" +
                "código = " + codigo +
                ", nombre = '" + nombre + '\'' +
                ", precio = " + precio +
                ", categoría = '" + categoria.getNombre() + '\'' +
                ", tipo = '" + getTipoProducto() + '\'' +
                ", detalle = '" + getDetalleEspecifico() + '\'' +
                ", precio final = " + calcularPrecioFinal() +
                '}';
    }
}
