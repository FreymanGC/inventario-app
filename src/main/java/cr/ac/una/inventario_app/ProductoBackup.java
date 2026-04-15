package cr.ac.una.inventario_app;

import java.io.Serializable;

public class ProductoBackup implements Serializable {

    private int id;
    private String nombre;
    private double precio;
    private int stock;
    private String categoria;

    public ProductoBackup(int id, String nombre, double precio, int stock, String categoria) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.categoria = categoria;
    }
}