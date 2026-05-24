package com.transfor.producto.model;

public class ProductoElectro extends Producto {

    private int garantiaMeses;

    // constructor    
    public ProductoElectro(int codigo, String nombre, double precio, Categoria categoria, int garantiaMeses) {
        super(codigo, nombre, precio, categoria);
        this.garantiaMeses = garantiaMeses;
    }

    // getters y setters
    public int getGarantiaMeses() {
        return garantiaMeses;
    }

    public void setGarantiaMeses(int garantiaMeses) {
        this.garantiaMeses = garantiaMeses;
    }

    @Override
    public String getTipoProducto() {
        return "Electro";
    }

    @Override
    public String getDetalleEspecifico() {
        return "Garantía: " + garantiaMeses + " meses";
    }
 
    @Override
    public double calcularPrecioFinal() {
        if (garantiaMeses > 12) {
            return getPrecio() * 1.10;
        }
        return Math.round(getPrecio() * 100.0) / 100.0;
    }
    
}
