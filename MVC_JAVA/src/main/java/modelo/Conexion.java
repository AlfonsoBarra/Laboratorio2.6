package modelo; 

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    
    private static final String DATABASE = "ModeloDual";
    private static final String URL = "jdbc:mysql://localhost:3306/" + DATABASE;
    private static final String USER = "root";
    private static final String PASSWORD = ""; 

    public static Connection getConexion() {
        Connection cn = null;
        try {
            
            Class.forName("com.mysql.cj.jdbc.Driver");
            cn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Conexión exitosa a la base de datos: " + DATABASE);
        } catch (ClassNotFoundException e) {
            System.err.println("ERROR: No se encontró el Driver de MySQL.");
        } catch (SQLException e) {
            System.err.println("ERROR de conexión: " + e.getMessage());
        }
        return cn;
    }

    
    public static void main(String[] args) {
        getConexion();
    }
}