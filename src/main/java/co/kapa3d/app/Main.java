package co.kapa3d.app;
import co.kapa3d.dao.ProductoDAO;
import co.kapa3d.database.ConexionBD;
import co.kapa3d.model.Producto;
import java.math.BigDecimal;
import java.sql.*;
import java.util.Scanner;
public class Main {
 private static final Scanner in=new Scanner(System.in); private static final ProductoDAO dao=new ProductoDAO();
 public static void main(String[] args){try(Connection c=ConexionBD.obtenerConexion()){System.out.println("Conexión JDBC exitosa: "+c.getCatalog());}catch(SQLException e){System.out.println("Error de conexión: "+e.getMessage());return;}
 int op;do{System.out.println("\n=== KAPA 3D | PRODUCTOS ===\n1. Registrar\n2. Consultar\n3. Actualizar\n4. Eliminar\n0. Salir");op=entero("Opción: ");try{switch(op){case 1->registrar();case 2->dao.consultarTodos().forEach(System.out::println);case 3->actualizar();case 4->eliminar();case 0->System.out.println("Hasta pronto.");default->System.out.println("Opción inválida.");}}catch(SQLException e){System.out.println("Error de base de datos: "+e.getMessage());}}while(op!=0);}
 private static Producto leer(){System.out.print("Nombre: ");String n=in.nextLine().trim();System.out.print("Descripción: ");String d=in.nextLine().trim();System.out.print("Precio: ");BigDecimal p=new BigDecimal(in.nextLine().trim().replace(",","."));int t=entero("Tiempo de producción (horas): ");System.out.print("Activo (S/N): ");boolean a=in.nextLine().trim().equalsIgnoreCase("S");if(n.isBlank()||p.signum()<0||t<0)throw new IllegalArgumentException("Datos inválidos.");return new Producto(n,d,p,t,a);}
 private static void registrar()throws SQLException{dao.insertar(leer());System.out.println("Producto registrado.");}
 private static void actualizar()throws SQLException{int id=entero("ID a actualizar: ");if(dao.consultarPorId(id)==null){System.out.println("No encontrado.");return;}Producto p=leer();p.setIdProducto(id);System.out.println(dao.actualizar(p)?"Producto actualizado.":"Sin cambios.");}
 private static void eliminar()throws SQLException{int id=entero("ID a eliminar: ");System.out.println(dao.eliminar(id)?"Producto eliminado.":"No encontrado.");}
 private static int entero(String m){System.out.print(m);return Integer.parseInt(in.nextLine().trim());}
}
