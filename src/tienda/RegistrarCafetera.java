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

public class RegistrarCafetera extends JFrame {

	private static final long serialVersionUID = 1L;
	private JTextField txtCodigo;
	private JTextField txtModelo;
	private JTextField txtPrecio;
	private JTextField txtStock;

	public RegistrarCafetera() {
		setTitle("Registrar Cafetera");
		setSize(360, 260);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

		JPanel panel = new JPanel(new GridLayout(5, 2, 8, 8));
		panel.setBackground(new Color(255, 235, 205));
		panel.setBorder(new EmptyBorder(15, 15, 15, 15));

		JLabel label = new JLabel("Codigo:");
		label.setFont(new Font("Tahoma", Font.BOLD, 11));
		label.setBackground(new Color(128, 64, 0));
		panel.add(label);
		txtCodigo = new JTextField();
		panel.add(txtCodigo);

		JLabel label_1 = new JLabel("Modelo:");
		label_1.setBackground(new Color(128, 64, 0));
		label_1.setFont(new Font("Tahoma", Font.BOLD, 11));
		panel.add(label_1);
		txtModelo = new JTextField();
		panel.add(txtModelo);

		JLabel label_2 = new JLabel("Precio (S/):");
		label_2.setBackground(new Color(128, 64, 0));
		label_2.setFont(new Font("Tahoma", Font.BOLD, 11));
		panel.add(label_2);
		txtPrecio = new JTextField();
		panel.add(txtPrecio);

		JLabel label_3 = new JLabel("Stock:");
		label_3.setBackground(new Color(128, 64, 0));
		label_3.setFont(new Font("Tahoma", Font.BOLD, 11));
		panel.add(label_3);
		txtStock = new JTextField();
		panel.add(txtStock);

		JButton btnGuardar = new JButton("Guardar");
		btnGuardar.setBackground(new Color(128, 64, 0));
		btnGuardar.setForeground(new Color(255, 255, 255));
		JButton btnCerrar = new JButton("Cerrar");
		btnCerrar.setBackground(new Color(218, 165, 32));
		btnCerrar.setForeground(new Color(255, 255, 255));
		panel.add(btnGuardar);
		panel.add(btnCerrar);

		getContentPane().add(panel);
		
		txtCodigo.addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                if (!Character.isLetterOrDigit(c) && c != ' ') {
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

		btnGuardar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				guardar();
			}
		});

		btnCerrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});
	}

	private void guardar() {
		String codigo = txtCodigo.getText().trim();
		String modelo = txtModelo.getText().trim();
		String precioStr = txtPrecio.getText().trim();
		String stockStr = txtStock.getText().trim();

		if (codigo.isEmpty() || modelo.isEmpty() || precioStr.isEmpty() || stockStr.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Complete todos los campos.");
			return;
		}

		try {
			double precio = Double.parseDouble(precioStr);
			int stock = Integer.parseInt(stockStr);

			if (precio <= 0 || stock < 0) {
				JOptionPane.showMessageDialog(this, "Ingrese precio mayor a 0 y stock valido.");
				return;
			}

			boolean ok = Tienda.registrarCafetera(codigo, modelo, precio, stock);
			if (ok) {
				JOptionPane.showMessageDialog(this, "Cafetera registrada correctamente.");
				txtCodigo.setText("");
				txtModelo.setText("");
				txtPrecio.setText("");
				txtStock.setText("");
			} else {
				JOptionPane.showMessageDialog(this, "El codigo ya existe.");
			}
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(this, "Precio y stock deben ser numericos.");
		}
	}
}
