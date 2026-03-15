package config;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {
    // Si usas XAMPP, el usuario es "root" y la clave es vacía ""
    private static final String URL = "jdbc:mysql://localhost:3306/proyecto_sena";
    private static final String USER = "root";
    private static final String PASS = "";

    public static Connection conectar() {
        Connection con = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(URL, USER, PASS);
            System.out.println("¡CONEXIÓN EXITOSA CON JDBC!");
        } catch (Exception e) {
            System.out.println("Error de conexión: " + e.getMessage());
        }
        return con;
    }
}