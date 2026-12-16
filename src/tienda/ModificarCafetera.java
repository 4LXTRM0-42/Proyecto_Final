package tienda;

import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import java.awt.Font;

public class ModificarCafetera extends JFrame {

	private static final long serialVersionUID = 1L;
	private JTextField txtCodigo;
	private JTextField txtModelo;
	private JTextField txtPrecio;
	private JTextField txtStock;

	public ModificarCafetera() {
		setTitle("Modificar Cafetera");
		setSize(380, 290);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

		JPanel panel = new JPanel(new GridLayout(6, 2, 8, 8));
		panel.setBackground(new Color(255, 235, 205));
		panel.setBorder(new EmptyBorder(15, 15, 15, 15));

		JLabel label_3 = new JLabel("Codigo:");
		label_3.setFont(new Font("Tahoma", Font.BOLD, 11));
		label_3.setBackground(new Color(128, 64, 0));
		panel.add(label_3);
		txtCodigo = new JTextField();
		panel.add(txtCodigo);

		JButton btnBuscar = new JButton("Cargar Datos");
		btnBuscar.setFont(new Font("Tahoma", Font.BOLD, 11));
		btnBuscar.setForeground(new Color(128, 64, 0));
		btnBuscar.setBackground(new Color(218, 165, 32));
		panel.add(new JLabel(""));
		panel.add(btnBuscar);

		JLabel label = new JLabel("Nuevo Modelo:");
		label.setBackground(new Color(128, 64, 0));
		label.setFont(new Font("Tahoma", Font.BOLD, 11));
		panel.add(label);
		txtModelo = new JTextField();
		panel.add(txtModelo);

		JLabel label_1 = new JLabel("Nuevo Precio (S/):");
		label_1.setFont(new Font("Tahoma", Font.BOLD, 11));
		label_1.setBackground(new Color(128, 64, 0));
		panel.add(label_1);
		txtPrecio = new JTextField();
		panel.add(txtPrecio);

		JLabel label_2 = new JLabel("Nuevo Stock:");
		label_2.setBackground(new Color(128, 64, 0));
		label_2.setFont(new Font("Tahoma", Font.BOLD, 11));
		panel.add(label_2);
		txtStock = new JTextField();
		panel.add(txtStock);

		JButton btnGuardar = new JButton("Guardar Cambios");
		btnGuardar.setBackground(new Color(128, 64, 0));
		btnGuardar.setForeground(new Color(255, 255, 255));
		btnGuardar.setFont(new Font("Tahoma", Font.BOLD, 11));
		JButton btnCerrar = new JButton("Cerrar");
		btnCerrar.setBackground(new Color(218, 165, 32));
		btnCerrar.setForeground(new Color(128, 64, 0));
		btnCerrar.setFont(new Font("Tahoma", Font.BOLD, 11));
		panel.add(btnGuardar);
		panel.add(btnCerrar);

		getContentPane().add(panel);
		
		txtCodigo.addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                if (!Character.isDigit(c)) {
                    e.consume();
                }
            }
        });
		txtModelo.addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                if (!Character.isLetterOrDigit(c) && c != ' ') {
                    e.consume();
                }
            }
        });
		txtPrecio.addKeyListener(new java.awt.event.KeyAdapter() {
		    public void keyTyped(java.awt.event.KeyEvent evt) {
		        char c = evt.getKeyChar();
		        String precio = txtPrecio.getText();
		        boolean esValido = Character.isDigit(c) || c == '.' || c == ',';
		        if (!esValido) {
		            evt.consume(); 
		            return;
		        }
		        if (c == '.' && precio.contains(".")) {
		            evt.consume();
		        }
		       
		    }
		});
		 txtStock.addKeyListener(new KeyAdapter() {
	            public void keyTyped(KeyEvent e) {
	                char c = e.getKeyChar();
	                if (!Character.isDigit(c)) {
	                    e.consume();
	                }
	            }
	        });
		btnBuscar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				cargar();
			}
		});

		btnGuardar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				guardarCambios();
			}
		});

		btnCerrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});
	}

	private void cargar() {
		String codigo = txtCodigo.getText().trim();
		Tienda.Cafetera c = Tienda.buscarPorCodigo(codigo);
		if (c != null) {
			txtModelo.setText(c.modelo);
			txtPrecio.setText(String.valueOf(c.precio));
			txtStock.setText(String.valueOf(c.stock));
		} else {
			JOptionPane.showMessageDialog(this, "Codigo no encontrado.");
		}
	}

	private void guardarCambios() {
		String codigo = txtCodigo.getText().trim();
		Tienda.Cafetera c = Tienda.buscarPorCodigo(codigo);
		if (c == null) {
			JOptionPane.showMessageDialog(this, "Primero busque un codigo valido.");
			return;
		}

		String modelo = txtModelo.getText().trim();
		String precioStr = txtPrecio.getText().trim();
		String stockStr = txtStock.getText().trim();

		if (modelo.isEmpty() || precioStr.isEmpty() || stockStr.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Complete todos los campos.");
			return;
		}

		try {
			double precio = Double.parseDouble(precioStr);
			int stock = Integer.parseInt(stockStr);

			if (precio <= 0 || stock < 0) {
				JOptionPane.showMessageDialog(this, "Ingrese valores validos.");
				return;
			}

			c.modelo = modelo;
			c.precio = precio;
			c.stock = stock;
			JOptionPane.showMessageDialog(this, "Cafetera actualizada correctamente.");
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(this, "Precio y stock deben ser numericos.");
		}
	}
}
