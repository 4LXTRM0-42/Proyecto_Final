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

public class EliminarCafetera extends JFrame {

	private static final long serialVersionUID = 1L;
	private JTextField txtCodigo;
	private JTextField txtModelo;

	public EliminarCafetera() {
		setTitle("Eliminar Cafetera");
		setSize(360, 210);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

		JPanel panel = new JPanel(new GridLayout(4, 2, 8, 8));
		panel.setBackground(new Color(255, 228, 181));
		panel.setBorder(new EmptyBorder(15, 15, 15, 15));

		JLabel label_1 = new JLabel("Codigo:");
		label_1.setFont(new Font("Tahoma", Font.BOLD, 11));
		label_1.setForeground(new Color(139, 69, 19));
		panel.add(label_1);
		txtCodigo = new JTextField();
		panel.add(txtCodigo);

		JButton btnBuscar = new JButton("Verificar");
		btnBuscar.setFont(new Font("Tahoma", Font.BOLD, 11));
		btnBuscar.setForeground(new Color(139, 69, 19));
		btnBuscar.setBackground(new Color(218, 165, 32));
		panel.add(new JLabel(""));
		panel.add(btnBuscar);

		JLabel label = new JLabel("Modelo:");
		label.setForeground(new Color(139, 69, 19));
		label.setFont(new Font("Tahoma", Font.BOLD, 11));
		panel.add(label);
		txtModelo = new JTextField();
		txtModelo.setEditable(false);
		panel.add(txtModelo);

		JButton btnEliminar = new JButton("Eliminar");
		btnEliminar.setFont(new Font("Tahoma", Font.BOLD, 11));
		btnEliminar.setForeground(new Color(255, 255, 255));
		btnEliminar.setBackground(new Color(165, 42, 42));
		JButton btnCerrar = new JButton("Cerrar");
		btnCerrar.setBackground(new Color(218, 165, 32));
		btnCerrar.setForeground(new Color(139, 69, 19));
		btnCerrar.setFont(new Font("Tahoma", Font.BOLD, 11));
		panel.add(btnEliminar);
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
				Tienda.Cafetera c = Tienda.buscarPorCodigo(txtCodigo.getText());
				if (c != null) {
					txtModelo.setText(c.modelo);
				} else {
					txtModelo.setText("");
					JOptionPane.showMessageDialog(null, "No se encontro el codigo.");
				}
			}
		});
		btnEliminar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				eliminar();
			}
		});
		btnCerrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});
	}
		private void eliminar() {
		String codigo = txtCodigo.getText().trim();
		Tienda.Cafetera c = Tienda.buscarPorCodigo(codigo);
		if (c == null) {
			JOptionPane.showMessageDialog(this, "Ingrese un codigo valido.");
			return;
		}

		int rpta = JOptionPane.showConfirmDialog(this,
				"Seguro de eliminar la cafetera " + c.modelo + "?",
				"Confirmar eliminacion",
				JOptionPane.YES_NO_OPTION);

		if (rpta == JOptionPane.YES_OPTION) {
			Tienda.eliminarCafetera(codigo);
			txtCodigo.setText("");
			txtModelo.setText("");
			JOptionPane.showMessageDialog(this, "Cafetera eliminada.");
		}
	}
}
