
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {
    // Ajusta el nombre de tu base de datos si es diferente a cjbakego_db
    private static final String URL = "jdbc:mysql://localhost:3306/cjbakego_db?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";       // Tu usuario de MySQL
    private static final String PASSWORD = "2509";   // Tu contraseña de MySQL

    public static Connection obtenerConexion() {
        Connection conexion = null;
        try {
            // Le indicamos a Java que use el conector que acabas de referenciar
            Class.forName("com.mysql.cj.jdbc.Driver");
            conexion = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("✅ ¡Conexión exitosa a la base de datos de CJBakeGo!");
        } catch (ClassNotFoundException e) {
            System.out.println("❌ Error: No se encontró el driver de MySQL.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("❌ Error: Falló la conexión al servidor de la base de datos.");
            e.printStackTrace();
        }
        return conexion;
    }
}