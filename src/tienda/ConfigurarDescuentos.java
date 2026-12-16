package tienda;

import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import java.awt.Font;

public class ConfigurarDescuentos extends JFrame {

	private static final long serialVersionUID = 1L;
	private JTextField txtPorcentaje;

	public ConfigurarDescuentos() {
		setTitle("Configurar Descuentos");
		setSize(350, 160);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

		JPanel panel = new JPanel(new GridLayout(2, 2, 8, 8));
		panel.setBackground(new Color(255, 228, 181));
		panel.setBorder(new EmptyBorder(15, 15, 15, 15));

		JLabel label = new JLabel("Descuento (% desde 2 unid.):");
		label.setForeground(new Color(139, 69, 19));
		label.setFont(new Font("Tahoma", Font.BOLD, 11));
		panel.add(label);
		txtPorcentaje = new JTextField(String.valueOf(Tienda.porcentajeDescuento));
		panel.add(txtPorcentaje);

		JButton btnGuardar = new JButton("Guardar");
		btnGuardar.setFont(new Font("Tahoma", Font.BOLD, 11));
		btnGuardar.setForeground(new Color(255, 255, 255));
		btnGuardar.setBackground(new Color(0, 100, 0));
		JButton btnCerrar = new JButton("Cerrar");
		btnCerrar.setBackground(new Color(218, 165, 32));
		btnCerrar.setForeground(new Color(139, 69, 19));
		panel.add(btnGuardar);
		panel.add(btnCerrar);

		getContentPane().add(panel);

		btnGuardar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					double p = Double.parseDouble(txtPorcentaje.getText().trim());
					if (p < 0 || p > 100) {
						JOptionPane.showMessageDialog(null, "Ingrese un porcentaje entre 0 y 100.");
						return;
					}
					Tienda.porcentajeDescuento = p;
					JOptionPane.showMessageDialog(null, "Descuento actualizado.");
				} catch (NumberFormatException ex) {
					JOptionPane.showMessageDialog(null, "Ingrese un valor numerico.");
				}
			}
		});

		btnCerrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});
	}
}
