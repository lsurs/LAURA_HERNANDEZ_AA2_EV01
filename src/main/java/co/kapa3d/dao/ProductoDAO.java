package co.kapa3d.dao;
import co.kapa3d.database.ConexionBD;
import co.kapa3d.model.Producto;
import java.sql.*;
import java.util.*;
public class ProductoDAO {
 public void insertar(Producto p)throws SQLException{String sql="INSERT INTO producto(nombre,descripcion,precio,tiempo_produccion,activo) VALUES(?,?,?,?,?)";try(Connection c=ConexionBD.obtenerConexion();PreparedStatement s=c.prepareStatement(sql)){parametros(s,p);s.executeUpdate();}}
 public List<Producto> consultarTodos()throws SQLException{List<Producto> lista=new ArrayList<>();String sql="SELECT * FROM producto ORDER BY id_producto";try(Connection c=ConexionBD.obtenerConexion();PreparedStatement s=c.prepareStatement(sql);ResultSet r=s.executeQuery()){while(r.next())lista.add(mapear(r));}return lista;}
 public Producto consultarPorId(int id)throws SQLException{try(Connection c=ConexionBD.obtenerConexion();PreparedStatement s=c.prepareStatement("SELECT * FROM producto WHERE id_producto=?")){s.setInt(1,id);try(ResultSet r=s.executeQuery()){return r.next()?mapear(r):null;}}}
 public boolean actualizar(Producto p)throws SQLException{String sql="UPDATE producto SET nombre=?,descripcion=?,precio=?,tiempo_produccion=?,activo=? WHERE id_producto=?";try(Connection c=ConexionBD.obtenerConexion();PreparedStatement s=c.prepareStatement(sql)){parametros(s,p);s.setInt(6,p.getIdProducto());return s.executeUpdate()>0;}}
 public boolean eliminar(int id)throws SQLException{try(Connection c=ConexionBD.obtenerConexion();PreparedStatement s=c.prepareStatement("DELETE FROM producto WHERE id_producto=?")){s.setInt(1,id);return s.executeUpdate()>0;}}
 private void parametros(PreparedStatement s,Producto p)throws SQLException{s.setString(1,p.getNombre());s.setString(2,p.getDescripcion());s.setBigDecimal(3,p.getPrecio());s.setInt(4,p.getTiempoProduccion());s.setBoolean(5,p.isActivo());}
 private Producto mapear(ResultSet r)throws SQLException{return new Producto(r.getInt("id_producto"),r.getString("nombre"),r.getString("descripcion"),r.getBigDecimal("precio"),r.getInt("tiempo_produccion"),r.getBoolean("activo"));}
}
