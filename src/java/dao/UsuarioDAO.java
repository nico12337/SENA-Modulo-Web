package dao;

import config.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class UsuarioDAO {
    
    public void crearUsuario(String nombre, String correo) {
        // Llamamos a la conexión que ya probaste con éxito
        Connection con = Conexion.conectar();
        String sql = "INSERT INTO usuarios (nombre, correo) VALUES (?, ?)";
        
        try {
            if (con != null) {
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setString(1, nombre);
                ps.setString(2, correo);
                ps.executeUpdate();
                System.out.println("¡PUNTO 2 CUMPLIDO: Usuario guardado con éxito!");
            }
        } catch (Exception e) {
            System.out.println("Error al guardar: " + e.getMessage());
        }
    }
}