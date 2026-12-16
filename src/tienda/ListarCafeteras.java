package tienda;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.border.EmptyBorder;
import java.awt.Color;

public class ListarCafeteras extends JFrame {

	private static final long serialVersionUID = 1L;
	private JTextArea txtLista;

	public ListarCafeteras() {
		setTitle("Listado de Cafeteras");
		setSize(450, 320);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

		JPanel panel = new JPanel(new BorderLayout(10, 10));
		panel.setBackground(new Color(255, 228, 196));
		panel.setBorder(new EmptyBorder(15, 15, 15, 15));

		txtLista = new JTextArea();
		txtLista.setBackground(new Color(255, 248, 220));
		txtLista.setEditable(false);
		panel.add(new JScrollPane(txtLista), BorderLayout.CENTER);

		JPanel panelBotones = new JPanel();
		panelBotones.setBackground(new Color(255, 228, 181));
		JButton btnActualizar = new JButton("Actualizar Lista");
		btnActualizar.setForeground(new Color(255, 255, 255));
		btnActualizar.setBackground(new Color(128, 64, 0));
		JButton btnCerrar = new JButton("Cerrar");
		btnCerrar.setForeground(new Color(255, 255, 255));
		btnCerrar.setBackground(new Color(244, 164, 96));
		panelBotones.add(btnActualizar);
		panelBotones.add(btnCerrar);
		panel.add(panelBotones, BorderLayout.SOUTH);

		getContentPane().add(panel);

		btnActualizar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				mostrarLista();
			}
		});

		btnCerrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});

		mostrarLista();
	}

	private void mostrarLista() {
		String texto = "LISTADO DE CAFETERAS\n";
		texto += "==========================================\n";

		if (Tienda.cafeteras.isEmpty()) {
			texto += "No hay cafeteras registradas.\n";
		} else {
			for (int i = 0; i < Tienda.cafeteras.size(); i++) {
				Tienda.Cafetera c = Tienda.cafeteras.get(i);
				texto += "Codigo : " + c.codigo + "\n";
				texto += "Modelo : " + c.modelo + "\n";
				texto += "Precio : S/ " + String.format("%.2f", c.precio) + "\n";
				texto += "Stock  : " + c.stock + "\n";
				texto += "------------------------------------------\n";
			}
		}
		txtLista.setText(texto);
	}
}
