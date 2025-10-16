package pe.edu.vallegrande.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {

    private static final String URL = "jdbc:mysql://localhost:3306/wawalu_db?serverTimezone=UTC&useSSL=false";
    private static final String USER = "root";  // tu usuario MySQL
    private static final String PASS = "1234";  // tu contraseña MySQL

    // Método para obtener la conexión
    public static Connection getConnection() {
        try {
            // Cargar el driver (opcional desde JDBC 4.0, pero recomendable)
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (ClassNotFoundException e) {
            System.err.println("❌ Error: Driver MySQL no encontrado. Asegúrate de tener el conector en tu proyecto.");
        } catch (SQLException e) {
            System.err.println("❌ Error al conectar con la base de datos: " + e.getMessage());
        }
        return null; // Si falla, retorna null
    }
}
