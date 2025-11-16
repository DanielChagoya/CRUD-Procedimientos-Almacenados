
package principal;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class Conexion {

    private static final String URL = "jdbc:oracle:thin:@localhost:1521:orcl";
    private static final String USER = "daniel";
    private static final String PASSWORD = "12345";
    
    
    public static Connection conexion() {
    try {
        Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
        System.out.println("✅ Conexión establecida correctamente.");
        return con;
    } catch (SQLException e) {
        System.out.println("❌ Error al conectar: " + e.getMessage());
        e.printStackTrace();  // 🔍 Esto mostrará la causa exacta
        return null;
    }
}

}