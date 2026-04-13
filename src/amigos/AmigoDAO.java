package amigos;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AmigoDAO {
    
    public void insertar(String nombre, String telefono) {
        String sql = "INSERT INTO amigos (nombre, telefono) VALUES (?, ?)";
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, nombre);
            pstmt.setString(2, telefono);
            pstmt.executeUpdate();
            System.out.println("✅ Amigo insertado correctamente.");
        } catch (SQLException e) {
            System.out.println("❌ Error al insertar: " + e.getMessage());
        }
    }
    
    // 2. CONSULTAR TODOS (Leer)
    public void consultarTodos() {
        String sql = "SELECT * FROM amigos";
        try (Connection conn = ConexionBD.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            System.out.println("\n--- Lista de amigos ---");
            boolean hayDatos = false;
            while (rs.next()) {
                hayDatos = true;
                System.out.println("ID: " + rs.getInt("id") + 
                                   " | Nombre: " + rs.getString("nombre") + 
                                   " | Teléfono: " + rs.getString("telefono"));
            }
            if (!hayDatos) {
                System.out.println("No hay amigos registrados.");
            }
        } catch (SQLException e) {
            System.out.println("❌ Error al consultar: " + e.getMessage());
        }
    }
    
    // 3. ACTUALIZAR (Update)
    public void actualizar(int id, String nuevoNombre, String nuevoTelefono) {
        String sql = "UPDATE amigos SET nombre = ?, telefono = ? WHERE id = ?";
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, nuevoNombre);
            pstmt.setString(2, nuevoTelefono);
            pstmt.setInt(3, id);
            int filas = pstmt.executeUpdate();
            if (filas > 0) {
                System.out.println("✅ Amigo actualizado correctamente.");
            } else {
                System.out.println("❌ No se encontró ningún amigo con ID " + id);
            }
        } catch (SQLException e) {
            System.out.println("❌ Error al actualizar: " + e.getMessage());
        }
    }
    
    // 4. ELIMINAR (Delete)
    public void eliminar(int id) {
        String sql = "DELETE FROM amigos WHERE id = ?";
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            int filas = pstmt.executeUpdate();
            if (filas > 0) {
                System.out.println("✅ Amigo eliminado correctamente.");
            } else {
                System.out.println("❌ No se encontró ningún amigo con ID " + id);
            }
        } catch (SQLException e) {
            System.out.println("❌ Error al eliminar: " + e.getMessage());
        }
    }
}