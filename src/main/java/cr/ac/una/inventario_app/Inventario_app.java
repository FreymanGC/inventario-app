package cr.ac.una.inventario_app;

import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.sql.PreparedStatement;  
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Inventario_app {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/inventario_app";
        String user = "test";
        String password = "1234";

        try {
            Connection con = DriverManager.getConnection(url, user, password);

            // 🔹 1. MOSTRAR CATEGORÍAS
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM categoria");

            System.out.println("CATEGORIAS:");
            while (rs.next()) {
                int id = rs.getInt("id");
                String nombre = rs.getString("nombre");
                System.out.println(id + " - " + nombre);
            }

            // 🔹 2. INSERTAR PRODUCTO
            String sqlProducto = "INSERT INTO producto(nombre, precio, stock, categoria_id) VALUES (?, ?, ?, ?)";
            PreparedStatement psProducto = con.prepareStatement(sqlProducto);

            psProducto.setString(1, "Mouse Gamer");
            psProducto.setDouble(2, 15000.00);
            psProducto.setInt(3, 5);
            psProducto.setInt(4, 1);

            psProducto.executeUpdate();
            System.out.println("\nProducto insertado correctamente 🔥");

            // 🔹 3. MOSTRAR PRODUCTOS CON JOIN
            String sqlJoin = "SELECT p.id, p.nombre, p.precio, p.stock, c.nombre AS categoria " +
                    "FROM producto p INNER JOIN categoria c ON p.categoria_id = c.id";

            Statement stmtJoin = con.createStatement();
            ResultSet rsJoin = stmtJoin.executeQuery(sqlJoin);

            System.out.println("\nPRODUCTOS:");
            while (rsJoin.next()) {
                int id = rsJoin.getInt("id");
                String nombre = rsJoin.getString("nombre");
                double precio = rsJoin.getDouble("precio");
                int stock = rsJoin.getInt("stock");
                String categoria = rsJoin.getString("categoria");

                System.out.println(id + " - " + nombre + " - ₡" + precio + " - Stock: " + stock + " - " + categoria);
            }

            // 🔹 4. RESPALDO BINARIO 🔥
            ArrayList<ProductoBackup> lista = new ArrayList<>();

            ResultSet rsBackup = stmtJoin.executeQuery(sqlJoin);

            while (rsBackup.next()) {
                lista.add(new ProductoBackup(
                        rsBackup.getInt("id"),
                        rsBackup.getString("nombre"),
                        rsBackup.getDouble("precio"),
                        rsBackup.getInt("stock"),
                        rsBackup.getString("categoria")
                ));
            }

            ObjectOutputStream salida = new ObjectOutputStream(new FileOutputStream("productos.dat"));
            salida.writeObject(lista);
            salida.close();

            System.out.println("\nRespaldo generado correctamente 🔥");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}