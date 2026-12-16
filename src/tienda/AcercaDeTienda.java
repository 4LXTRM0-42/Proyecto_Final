package tienda;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.border.EmptyBorder;
import java.awt.Font;
import java.awt.Color;

public class AcercaDeTienda extends JFrame {

	private static final long serialVersionUID = 1L;

	public AcercaDeTienda() {
		setTitle("Acerca de " + Tienda.nombreTienda);
		setSize(360, 220);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

		JPanel panel = new JPanel(new BorderLayout(10, 10));
		panel.setBackground(new Color(255, 228, 181));
		panel.setBorder(new EmptyBorder(15, 15, 15, 15));

		JTextArea info = new JTextArea();
		info.setForeground(new Color(139, 69, 19));
		info.setBackground(new Color(255, 235, 205));
		info.setFont(new Font("Monospaced", Font.BOLD, 13));
		info.setEditable(false);
		info.setText(
			"Tienda de Cafeteras\r\nVersion 1.0\r\n----------------------------\r\nHecho por\r\nAngel y Alexandro"
		);

		JButton btnCerrar = new JButton("Cerrar");
		btnCerrar.setFont(new Font("Tahoma", Font.BOLD, 11));
		btnCerrar.setForeground(new Color(255, 255, 255));
		btnCerrar.setBackground(new Color(139, 69, 19));
		btnCerrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});

		panel.add(info, BorderLayout.CENTER);
		panel.add(btnCerrar, BorderLayout.SOUTH);
		getContentPane().add(panel);
	}
}
