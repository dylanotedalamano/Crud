package crud;
import java.awt.EventQueue;

import javax.swing.JFrame;
import java.awt.Toolkit;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JSpinner;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.ImageIcon;

public class PantallaProducto {

	private JFrame frmCrudProductos;
	private JTextField txtNombre;
	private JTextField txtMarca;
	private JLabel lblPrecio;
	private JLabel lblStock;
	DataProducto dp = new DataProducto();
	private JSpinner spnPrecio;
	private JSpinner spnStock;
	private JButton btnCargar;
	Producto p=new Producto();
	private JButton btnEliminar;
	private JTextField txtIdProducto;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					PantallaProducto window = new PantallaProducto();
					window.frmCrudProductos.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public PantallaProducto() {
		initialize();
	}

	private void initialize() {
		frmCrudProductos = new JFrame();
		frmCrudProductos.setTitle("Crud Productos");
		frmCrudProductos.setIconImage(Toolkit.getDefaultToolkit().getImage(PantallaProducto.class.getResource("/IMG/QUE.jpg")));
		frmCrudProductos.setBounds(100, 100, 450, 300);
		frmCrudProductos.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmCrudProductos.getContentPane().setLayout(null);

		JLabel lblNombre = new JLabel("Nombre");
		lblNombre.setBounds(10, 32, 64, 14);
		frmCrudProductos.getContentPane().add(lblNombre);

		txtNombre = new JTextField();
		txtNombre.setBounds(68, 29, 96, 20);
		frmCrudProductos.getContentPane().add(txtNombre);
		txtNombre.setColumns(10);

		JLabel lblMarca = new JLabel("Marca");
		lblMarca.setBounds(10, 64, 64, 14);
		frmCrudProductos.getContentPane().add(lblMarca);

		txtMarca = new JTextField();
		txtMarca.setColumns(10);
		txtMarca.setBounds(68, 61, 96, 20);
		frmCrudProductos.getContentPane().add(txtMarca);

		JLabel lblPrecio = new JLabel("Precio");
		lblPrecio.setBounds(10, 94, 64, 14);
		frmCrudProductos.getContentPane().add(lblPrecio);

		spnPrecio = new JSpinner();
		spnPrecio.setBounds(68, 91, 96, 20);
		frmCrudProductos.getContentPane().add(spnPrecio);

		JLabel lblStock = new JLabel("Stock");
		lblStock.setBounds(10, 124, 64, 14);
		frmCrudProductos.getContentPane().add(lblStock);

		spnStock = new JSpinner();
		spnStock.setBounds(68, 119, 96, 20);
		frmCrudProductos.getContentPane().add(spnStock);

		JButton btnAgregar = new JButton("Agregar");
		btnAgregar.setIcon(null);
		btnAgregar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					Producto p = new Producto(Integer.parseInt(txtIdProducto.getText().toString()),txtNombre.getText(),
							txtMarca.getText(),
							Integer.parseInt(spnPrecio.getValue().toString()),
							Integer.parseInt(spnStock.getValue().toString()));
					if (p.insertarProducto()) {
						JOptionPane.showConfirmDialog(null, "SE INSERTO CORRECTAMENTE");
						limpiarcampòs();
					} else {
						JOptionPane.showConfirmDialog(null, "ERROR AL  INSERTAR");
					}

				} catch (Exception e2) {
					e2.printStackTrace();
					JOptionPane.showConfirmDialog(null, "ERROR AL  INSERTAR");
				}
			}
		});
		btnAgregar.setBounds(182, 32, 96, 37);
		frmCrudProductos.getContentPane().add(btnAgregar);
		
		btnCargar = new JButton("Cargar");
		btnCargar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					int idProducto=Integer.parseInt(JOptionPane.showInputDialog(null, "id a Cargar?").toString());
					p.setIdProducto(idProducto);
					if (p.CargarProducto()) {
						txtIdProducto.setText(""+p.getIdProducto());
						txtNombre.setText(p.getNombre());
						txtMarca.setText(p.getMarca());
						spnPrecio.setValue(p.getPrecio());
						spnStock.setValue(p.getStock());
						JOptionPane.showConfirmDialog(null, "SE CARGO CORRECTAMENTE");
					
					} else {
						JOptionPane.showConfirmDialog(null, "ERROR AL  CARGAR");
					}
					
				} catch (Exception e2) {
					e2.printStackTrace();
					JOptionPane.showConfirmDialog(null, "ERROR AL  CARGAR");
				}
			}
			
		});
		btnCargar.setBounds(304, 32, 96, 37);
		frmCrudProductos.getContentPane().add(btnCargar);
		
		btnEliminar = new JButton("Eliminar");
		btnEliminar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					int idProducto=Integer.parseInt(JOptionPane.showInputDialog(null, "id a eliminar?").toString());
					p.setIdProducto(idProducto);
					if (p.EliminarProducto()) {
						JOptionPane.showConfirmDialog(null, "SE ELIMINO CORRECTAMENTE");
					
					} else {
						JOptionPane.showConfirmDialog(null, "ERROR AL ELIMINAR");
					}
					
				} catch (Exception e2) {
					e2.printStackTrace();
					JOptionPane.showConfirmDialog(null, "ERROR AL ELIMINAR");
				}
			}
		});
		btnEliminar.setBounds(181, 89, 106, 22);
		frmCrudProductos.getContentPane().add(btnEliminar);
		
		JButton btnActualizar = new JButton("Actualizar");
		btnActualizar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					p.setIdProducto(Integer.parseInt(txtIdProducto.getText().toString()));
					p.setNombre(txtNombre.getText());
					p.setMarca(txtMarca.getText());
					p.setPrecio(Integer.parseInt(spnPrecio.getValue().toString()));
					p.setStock(Integer.parseInt(spnStock.getValue().toString()));
					if (p.actualizarProducto()) {
						JOptionPane.showConfirmDialog(null, "SE ACTUALIZO CORRECTAMENTE");
						limpiarcampòs();
					} else {
						JOptionPane.showConfirmDialog(null, "ERROR AL  ACTUALIZAR");
					}

				} catch (Exception e2) {
					JOptionPane.showConfirmDialog(null, "ERROR AL ACTUALIZAR");
				}
			}
		});
		btnActualizar.setBounds(311, 89, 96, 20);
		frmCrudProductos.getContentPane().add(btnActualizar);
		
		JLabel lblIdproducto = new JLabel("Idproducto");
		lblIdproducto.setBounds(10, 162, 64, 14);
		frmCrudProductos.getContentPane().add(lblIdproducto);
		
		txtIdProducto = new JTextField();
		txtIdProducto.setColumns(10);
		txtIdProducto.setBounds(88, 159, 96, 20);
		frmCrudProductos.getContentPane().add(txtIdProducto);
	}

	public void limpiarcampòs() {
		txtIdProducto.setText("");
		txtNombre.setText("");
		txtMarca.setText("");
		spnPrecio.setValue(0);
		spnStock.setValue(0);
	}
}