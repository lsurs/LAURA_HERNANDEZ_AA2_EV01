package co.kapa3d.database;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public final class ConexionBD {
 private static final String URL=System.getenv().getOrDefault("KAPA_DB_URL","jdbc:mysql://localhost:3306/kapa3d?useSSL=false&serverTimezone=UTC");
 private static final String USER=System.getenv().getOrDefault("KAPA_DB_USER","root");
 private static final String PASSWORD=System.getenv().getOrDefault("KAPA_DB_PASSWORD","");
 private ConexionBD(){}
 public static Connection obtenerConexion() throws SQLException { return DriverManager.getConnection(URL,USER,PASSWORD); }
}
