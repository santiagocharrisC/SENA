package amigos;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {
    private static final String URL = "jdbc:mysql://localhost:3306/amigos";
    private static final String USUARIO = "root";
    private static final String CONTRASENA = "Sa20041#"; 

    public static Connection getConnection() {
        try {
            Connection conn = DriverManager.getConnection(URL, USUARIO, CONTRASENA);
            System.out.println("✅ Conexion exitosa a la base de datos amigos");
            return conn;  
        } catch (SQLException e) {
            System.out.println("❌ Error de conexion: " + e.getMessage());
            return null;
        }
    }
} 