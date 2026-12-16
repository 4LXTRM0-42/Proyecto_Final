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

public class ConfigurarObsequios extends JFrame {

	private static final long serialVersionUID = 1L;
	private JTextField txtMinimo;
	private JTextField txtObsequio;

	public ConfigurarObsequios() {
		setTitle("Configurar Obsequios");
		setSize(370, 190);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

		JPanel panel = new JPanel(new GridLayout(3, 2, 8, 8));
		panel.setBackground(new Color(255, 228, 181));
		panel.setBorder(new EmptyBorder(15, 15, 15, 15));

		JLabel label = new JLabel("Cantidad minima:");
		label.setForeground(new Color(139, 69, 19));
		label.setFont(new Font("Tahoma", Font.BOLD, 11));
		panel.add(label);
		txtMinimo = new JTextField(String.valueOf(Tienda.cantidadMinimaObsequio));
		panel.add(txtMinimo);

		JLabel label_1 = new JLabel("Descripcion obsequio:");
		label_1.setForeground(new Color(139, 69, 19));
		label_1.setFont(new Font("Tahoma", Font.BOLD, 11));
		panel.add(label_1);
		txtObsequio = new JTextField(Tienda.obsequio);
		panel.add(txtObsequio);

		JButton btnGuardar = new JButton("Guardar");
		btnGuardar.setBackground(new Color(0, 100, 0));
		btnGuardar.setForeground(new Color(255, 255, 255));
		btnGuardar.setFont(new Font("Tahoma", Font.BOLD, 11));
		JButton btnCerrar = new JButton("Cerrar");
		btnCerrar.setBackground(new Color(218, 165, 32));
		btnCerrar.setForeground(new Color(139, 69, 19));
		btnCerrar.setFont(new Font("Tahoma", Font.BOLD, 11));
		panel.add(btnGuardar);
		panel.add(btnCerrar);

		getContentPane().add(panel);

		btnGuardar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					int min = Integer.parseInt(txtMinimo.getText().trim());
					String obs = txtObsequio.getText().trim();
					if (min <= 0 || obs.isEmpty()) {
						JOptionPane.showMessageDialog(null, "Complete los datos correctamente.");
						return;
					}
					Tienda.cantidadMinimaObsequio = min;
					Tienda.obsequio = obs;
					JOptionPane.showMessageDialog(null, "Obsequio actualizado.");
				} catch (NumberFormatException ex) {
					JOptionPane.showMessageDialog(null, "La cantidad minima debe ser entera.");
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
