package co.kapa3d.model;
import java.math.BigDecimal;
public class Producto {
 private int idProducto; private String nombre; private String descripcion; private BigDecimal precio; private int tiempoProduccion; private boolean activo;
 public Producto(int id,String nombre,String descripcion,BigDecimal precio,int tiempo,boolean activo){this.idProducto=id;this.nombre=nombre;this.descripcion=descripcion;this.precio=precio;this.tiempoProduccion=tiempo;this.activo=activo;}
 public Producto(String nombre,String descripcion,BigDecimal precio,int tiempo,boolean activo){this(0,nombre,descripcion,precio,tiempo,activo);}
 public int getIdProducto(){return idProducto;} public void setIdProducto(int id){this.idProducto=id;}
 public String getNombre(){return nombre;} public String getDescripcion(){return descripcion;} public BigDecimal getPrecio(){return precio;} public int getTiempoProduccion(){return tiempoProduccion;} public boolean isActivo(){return activo;}
 @Override public String toString(){return "ID: "+idProducto+" | "+nombre+" | $"+precio+" | "+tiempoProduccion+" horas | "+(activo?"Activo":"Inactivo");}
}
