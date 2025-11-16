package pe.edu.vallegrande.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {

    private static final String URL = "jdbc:mysql://rony-mysql.cdw0sy0l6otr.us-east-1.rds.amazonaws.com:3306/wawalu_db?useSSL=false&serverTimezone=UTC";
    private static final String USER = "admin";
    private static final String PASS = "rony76605039";

    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection cn = DriverManager.getConnection(URL, USER, PASS);
            System.out.println("✅ Conexión exitosa a RDS");
            return cn;
        } catch (ClassNotFoundException e) {
            System.err.println("❌ Driver MySQL no encontrado");
        } catch (SQLException e) {
            System.err.println("❌ Error de conexión: " + e.getMessage());
        }
        return null;
    }
}