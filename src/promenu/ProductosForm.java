/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package promenu;

/**
 *
 * @author justi
 */
public class ProductosForm {
    private String descripcion;
    private int stock;
    private double precio;

    // Constructor normal
    public ProductosForm(String descripcion, int stock, double precio) {
        this.descripcion = descripcion;
        this.stock = stock;
        this.precio = precio;
    }

    // Constructor de COPIA PROFUNDA (crea un objeto nuevo e independiente)
    public ProductosForm(ProductosForm original) {
        this.descripcion = new String(original.descripcion);
        this.stock = original.stock;
        this.precio = original.precio;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public int getStock() {
        return stock;
    }

    public double getPrecio() {
        return precio;
    }
}
