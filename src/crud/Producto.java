package crud;
public class Producto {
	int idProducto;
	String nombre;
	String marca;
	int precio;
	int stock;
	
	DataProducto dp=new DataProducto();
	public Producto() {
	}
	public Producto(int idProducto, String nombre, String marca, int precio, int stock) {
		super();
		this.idProducto = idProducto;
		this.nombre = nombre;
		this.marca = marca;
		this.precio = precio;
		this.stock = stock;
	}
	public Producto( String nombre, String marca, int precio, int stock) {
		this.nombre = nombre;
		this.marca = marca;
		this.precio = precio;
		this.stock = stock;
	}
	public int getIdProducto() {
		return idProducto;
	}
	public void setIdProducto(int idProducto) {
		this.idProducto = idProducto;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getMarca() {
		return marca;
	}
	public void setMarca(String marca) {
		this.marca = marca;
	}
	public int getPrecio() {
		return precio;
	}
	public void setPrecio(int precio) {
		this.precio = precio;
	}
	public int getStock() {
		return stock;
	}
	public void setStock(int stock) {
		this.stock = stock;
	}
	public boolean insertarProducto() {
		return dp.insertarProducto(this);
	}
	public boolean CargarProducto() {
		return dp.CargarProducto(this);
	}
	public boolean EliminarProducto() {
		return dp.EliminarProducto(this.getIdProducto());
	}
	public boolean actualizarProducto() {
		// TODO Auto-generated method stub
		return false;
	}
	

}