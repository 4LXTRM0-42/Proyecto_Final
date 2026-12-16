package tienda;

import java.awt.BorderLayout;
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
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import java.awt.Font;

public class Vender extends JFrame {

	private static final long serialVersionUID = 1L;
	private JTextField txtCodigo;
	private JTextField txtCantidad;
	private JTextArea txtBoleta;

	public Vender() {
		setBackground(new Color(128, 64, 0));
		setTitle("Vender Cafetera");
		setSize(435, 347);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

		JPanel panelPrincipal = new JPanel();
		panelPrincipal.setBackground(new Color(255, 235, 205));
		panelPrincipal.setBorder(new EmptyBorder(15, 15, 15, 15));

		JPanel panelDatos = new JPanel(new GridLayout(3, 2, 8, 8));
		panelDatos.setBackground(new Color(255, 228, 196));
		panelDatos.setBounds(15, 15, 389, 85);
		JLabel label_1 = new JLabel("Codigo de Cafetera:");
		label_1.setForeground(new Color(128, 64, 0));
		label_1.setFont(new Font("Tahoma", Font.BOLD, 11));
		panelDatos.add(label_1);
		txtCodigo = new JTextField();
		panelDatos.add(txtCodigo);

		JLabel label = new JLabel("Cantidad:");
		label.setForeground(new Color(128, 64, 0));
		label.setFont(new Font("Tahoma", Font.BOLD, 11));
		panelDatos.add(label);
		txtCantidad = new JTextField();
		panelDatos.add(txtCantidad);

		JButton btnVender = new JButton("Procesar Venta");
		btnVender.setFont(new Font("Tahoma", Font.BOLD, 11));
		btnVender.setForeground(new Color(255, 255, 255));
		btnVender.setBackground(new Color(128, 64, 0));
		JButton btnCerrar = new JButton("Cerrar");
		btnCerrar.setFont(new Font("Tahoma", Font.BOLD, 11));
		btnCerrar.setForeground(Color.WHITE);
		btnCerrar.setBackground(Color.ORANGE);
		panelDatos.add(btnVender);
		panelDatos.add(btnCerrar);

		txtBoleta = new JTextArea();
		txtBoleta.setForeground(new Color(128, 64, 0));
		txtBoleta.setEditable(false);
		panelPrincipal.setLayout(null);

		panelPrincipal.add(panelDatos);
		JScrollPane scrollPane = new JScrollPane(txtBoleta);
		scrollPane.setBounds(15, 110, 389, 183);
		panelPrincipal.add(scrollPane);

		getContentPane().add(panelPrincipal);
		
		txtCodigo.addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                if (!Character.isDigit(c)) {
                    e.consume();
                }
            }
        });
		 txtCantidad.addKeyListener(new KeyAdapter() {
	            public void keyTyped(KeyEvent e) {
	                char c = e.getKeyChar();
	                if (!Character.isDigit(c)) {
	                    e.consume();
	                }
	            }
	        });

		btnVender.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				vender();
			}
		});

		btnCerrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});
	}

	private void vender() {
		String codigo = txtCodigo.getText().trim();
		String cantStr = txtCantidad.getText().trim();

		if (codigo.isEmpty() || cantStr.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Ingrese codigo y cantidad.");
			return;
		}

		Tienda.Cafetera c = Tienda.buscarPorCodigo(codigo);
		if (c == null) {
			JOptionPane.showMessageDialog(this, "Codigo de cafetera no existe.");
			return;
		}

		try {
			int cantidad = Integer.parseInt(cantStr);
			if (cantidad <= 0) {
				JOptionPane.showMessageDialog(this, "La cantidad debe ser mayor a 0.");
				return;
			}
			if (cantidad > c.stock) {
				JOptionPane.showMessageDialog(this, "Stock insuficiente. Disponible: " + c.stock);
				return;
			}

			double importeCompra = c.precio * cantidad;
			double porcentaje = 0;

			if (cantidad >= 1 && cantidad <= 5) {
				porcentaje = Tienda.porcentaje1;
			} else if (cantidad >= 6 && cantidad <= 10) {
				porcentaje = Tienda.porcentaje2;
			} else if (cantidad >= 11 && cantidad <= 15) {
				porcentaje = Tienda.porcentaje3;
			} else {
				porcentaje = Tienda.porcentaje4;
			}

			double descuento = importeCompra * (porcentaje / 100.0);
			double importePagar = importeCompra - descuento;

			String regalo = (cantidad >= Tienda.cantidadMinimaObsequio) ? Tienda.obsequio : "Ninguno";

			c.stock -= cantidad;

			String boleta = "BOLETA DE VENTA - " + Tienda.nombreTienda + "\n";
			boleta += "======================================\n";
			boleta += "Codigo          : " + c.codigo + "\n";
			boleta += "Modelo          : " + c.modelo + "\n";
			boleta += "Precio Unitario : S/ " + String.format("%.2f", c.precio) + "\n";
			boleta += "Cantidad        : " + cantidad + "\n";
			boleta += "Importe Compra  : S/ " + String.format("%.2f", importeCompra) + "\n";
			boleta += "Descuento (" + porcentaje + "%): S/ " + String.format("%.2f", descuento) + "\n";
			boleta += "Importe a Pagar : S/ " + String.format("%.2f", importePagar) + "\n";
			boleta += "Obsequio        : " + regalo + "\n";
			boleta += "Stock Restante  : " + c.stock + "\n";

			txtBoleta.setText(boleta);
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(this, "La cantidad debe ser un numero entero.");
		}
	}
}
