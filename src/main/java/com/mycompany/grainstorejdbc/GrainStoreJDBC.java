package com.mycompany.grainstorejdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;

public class GrainStoreJDBC{
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/GrainStoreJDBC";
        String user = "root";
        String pass = "";
        try {
            // se crea la conexion a la base de datos
            Connection conn = DriverManager.getConnection(url, user, pass);
            // se crea la sentencia para ejecutar hacia la base de datos
            Statement stmt = conn.createStatement();
            
            //LIMPIAR TABLA (evita duplicados)
            stmt.executeUpdate("DELETE FROM producto");
            stmt.executeUpdate("ALTER TABLE producto AUTO_INCREMENT = 1");
            
            System.out.println("Consulta");
            Consultar(stmt);
           System.out.println("INSERCION");
            // insertar producto
            stmt.executeUpdate("INSERT INTO producto (nombre, precio, stock, categoria) VALUES ('Arvejas', 2500, 5, 'granos')");
            stmt.executeUpdate("INSERT INTO producto (nombre, precio, stock, categoria) VALUES ('Lentejas', 3000, 8, 'granos')");
            stmt.executeUpdate("INSERT INTO producto (nombre, precio, stock, categoria) VALUES ('Frijol', 4000, 10, 'granos')");
            stmt.executeUpdate("INSERT INTO producto (nombre, precio, stock, categoria) VALUES ('Maiz', 2000, 15, 'cereal')");
            stmt.executeUpdate("INSERT INTO producto (nombre, precio, stock, categoria) VALUES ('Arroz', 1800, 20, 'cereal')");
            stmt.executeUpdate("INSERT INTO producto (nombre, precio, stock, categoria) VALUES ('Gaseosa', 3000, 12, 'bebida')");
            
            System.out.println("6 productos insertados");
            
            Consultar(stmt);
            System.out.println("ACTUALIZACION");
            // ACTUALIZAR TODO LOS DATOS 
            stmt.executeUpdate("UPDATE producto SET precio = precio + 500, stock = stock + 2");
            System.out.println("Todos los precios y stock de los productos actualizados");
            
            Consultar(stmt);
            //ACTUALIZAR 2 PRODUCTOS ESPECÍFICOS
            stmt.executeUpdate("UPDATE producto SET precio = 3500 WHERE nombre = 'Arvejas'");
            stmt.executeUpdate("UPDATE producto SET stock = 50 WHERE nombre = 'Lentejas'");
            System.out.println("Dos productos actualizados específicamente");
            
            Consultar(stmt);
            System.out.println("ELIMINACION");
            //ELIMINAR 2 PRODUCTOS
            stmt.executeUpdate("DELETE FROM producto WHERE id = 1");
            stmt.executeUpdate("DELETE FROM producto WHERE id = 2");
            System.out.println("2 productos eliminados");
            
            Consultar(stmt);
            
                    
        } catch (SQLException ex) {
            Logger.getLogger(GrainStoreJDBC.class.getName()).log(Level.SEVERE,  null, ex);
        }
    }

    private static void Consultar(Statement stmt) throws SQLException {
        // consulta de productos
        ResultSet rs = stmt.executeQuery("SELECT * FROM producto");
        while(rs.next()){
            System.out.println(
            "Id: " + rs.getInt("id")+ " - "+
            "Nombre: " + rs.getString("nombre")+ " - "+
            "Precio: " + rs.getDouble("precio")+ " - "+
            "Stock: " + rs.getInt("stock")+ " - "+
            "Categoria: " + rs.getString("categoria"));
        }
    }
}
