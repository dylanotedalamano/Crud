package crud;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DataProducto {
	Connection cx;
	
	public Connection conectarBD() {
		try {
			cx=DriverManager.getConnection("jdbc:mysql://localhost/crud", "root", "");
			System.out.println("CONEXION EXITOSA");
		} catch (SQLException e) {
			System.out.println("ERROR AL CONECTAR A BD");
			e.printStackTrace();
		}
		return cx;
	}

	public static void main(String[] args) {
		DataProducto dp=new DataProducto();
		dp.conectarBD();
		

	}

	public boolean insertarProducto(Producto p) {
		PreparedStatement ps;	
		try {
			ps=conectarBD().prepareStatement("INSERT INTO producto VALUES(null,?,?,?,?)");
			ps.setString(1, p.getNombre());
			ps.setString(2, p.getMarca());
			ps.setInt(3, p.getPrecio());
			ps.setInt(4, p.getStock());
			return ps.executeUpdate()>0;
		} catch (SQLException e) {
			return false;
		}
	
	}

	public boolean CargarProducto(Producto p) {
		PreparedStatement ps;
		ResultSet rs=null;
		try {
			ps=conectarBD().prepareStatement("SELECT * FROM producto WHERE idproducto=?");
			ps.setInt(1, p.getIdProducto());
			rs=ps.executeQuery();

			if(rs.next()) {
				p.setNombre(rs.getString(2));
				p.setMarca(rs.getString(3));
				p.setPrecio(rs.getInt(4));
				p.setStock(rs.getInt(5));
				return true;
			}else {
				return false;
			}
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean EliminarProducto(int idProducto) {
		PreparedStatement ps;	
		try {
			ps=conectarBD().prepareStatement("DELETE  FROM  producto WHERE idproducto=? ");
			ps.setInt(1, idProducto);
			return ps.executeUpdate()>0;
		} catch (SQLException e) {
			return false;
		}
	}

}