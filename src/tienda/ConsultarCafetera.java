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

public class ConsultarCafetera extends JFrame {

	private static final long serialVersionUID = 1L;
	private JTextField txtCodigo;
	private JTextField txtModelo;
	private JTextField txtPrecio;
	private JTextField txtStock;

	public ConsultarCafetera() {
		setTitle("Consultar Cafetera");
		setSize(360, 260);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

		JPanel panel = new JPanel(new GridLayout(5, 2, 8, 8));
		panel.setBackground(new Color(255, 228, 181));
		panel.setBorder(new EmptyBorder(15, 15, 15, 15));

		JLabel label_3 = new JLabel("Codigo a buscar:");
		label_3.setFont(new Font("Tahoma", Font.BOLD, 11));
		label_3.setForeground(new Color(139, 69, 19));
		panel.add(label_3);
		txtCodigo = new JTextField();
		panel.add(txtCodigo);

		JLabel label = new JLabel("Modelo:");
		label.setForeground(new Color(139, 69, 19));
		label.setFont(new Font("Tahoma", Font.BOLD, 11));
		panel.add(label);
		txtModelo = new JTextField();
		txtModelo.setEditable(false);
		panel.add(txtModelo);

		JLabel label_1 = new JLabel("Precio (S/):");
		label_1.setForeground(new Color(139, 69, 19));
		label_1.setFont(new Font("Tahoma", Font.BOLD, 11));
		panel.add(label_1);
		txtPrecio = new JTextField();
		txtPrecio.setEditable(false);
		panel.add(txtPrecio);

		JLabel label_2 = new JLabel("Stock:");
		label_2.setForeground(new Color(139, 69, 19));
		label_2.setFont(new Font("Tahoma", Font.BOLD, 11));
		panel.add(label_2);
		txtStock = new JTextField();
		txtStock.setEditable(false);
		panel.add(txtStock);

		JButton btnBuscar = new JButton("Buscar");
		btnBuscar.setBackground(new Color(139, 69, 19));
		btnBuscar.setFont(new Font("Tahoma", Font.BOLD, 11));
		btnBuscar.setForeground(new Color(255, 255, 255));
		JButton btnCerrar = new JButton("Cerrar");
		btnCerrar.setFont(new Font("Tahoma", Font.BOLD, 11));
		btnCerrar.setForeground(new Color(139, 69, 19));
		btnCerrar.setBackground(new Color(218, 165, 32));
		panel.add(btnBuscar);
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
		btnBuscar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				buscar();
			}
		});

		btnCerrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});
	}

	private void buscar() {
		String codigo = txtCodigo.getText().trim();
		if (codigo.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Ingrese un codigo.");
			return;
		}

		Tienda.Cafetera c = Tienda.buscarPorCodigo(codigo);
		if (c != null) {
			txtModelo.setText(c.modelo);
			txtPrecio.setText(String.format("%.2f", c.precio));
			txtStock.setText(String.valueOf(c.stock));
		} else {
			txtModelo.setText("");
			txtPrecio.setText("");
			txtStock.setText("");
			JOptionPane.showMessageDialog(this, "No se encontro la cafetera.");
		}
	}
}
