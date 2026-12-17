package tienda;

import java.awt.BorderLayout;
import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.ImageIcon;
import java.awt.Color;
import java.awt.Font;

public class Tienda extends JFrame implements ActionListener {

	private static final long serialVersionUID = 1L;

	public static class Cafetera {
		public String codigo;
		public String modelo;
		public double precio;
		public int stock;

		public Cafetera(String codigo, String modelo, double precio, int stock) {
			this.codigo = codigo;
			this.modelo = modelo;
			this.precio = precio;
			this.stock = stock;
		}
	}

	public static String nombreTienda = "Tienda de Cafeteras";
	public static double porcentaje1 = 7.5;  
	public static double porcentaje2 = 10.0; 
	public static double porcentaje3 = 12.5;
	public static double porcentaje4 = 15.0;
	public static int cantidadMinimaObsequio = 2;
	public static String obsequio = "Taza termica de regalo";
	public static ArrayList<Cafetera> cafeteras = new ArrayList<Cafetera>();

	static {
		cafeteras.add(new Cafetera("C01", "Oster PrimaLatte", 450.0, 8));
		cafeteras.add(new Cafetera("C02", "Black+Decker Espresso", 320.0, 12));
		cafeteras.add(new Cafetera("C03", "Hamilton Beach Drip", 180.0, 15));
	}

	public static Cafetera buscarPorCodigo(String codigo) {
		if (codigo == null) return null;
		for (int i = 0; i < cafeteras.size(); i++) {
			Cafetera c = cafeteras.get(i);
			if (c.codigo.equalsIgnoreCase(codigo.trim())) {
				return c;
			}
		}
		return null;
	}

	public static boolean registrarCafetera(String codigo, String modelo, double precio, int stock) {
		if (buscarPorCodigo(codigo) != null) {
			return false;
		}
		cafeteras.add(new Cafetera(codigo.trim().toUpperCase(), modelo.trim(), precio, stock));
		return true;
	}

	public static boolean eliminarCafetera(String codigo) {
		Cafetera c = buscarPorCodigo(codigo);
		if (c != null) {
			cafeteras.remove(c);
			return true;
		}
		return false;
	}

	private JMenuItem itemSalir;
	private JMenuItem itemRegistrar;
	private JMenuItem itemConsultar;
	private JMenuItem itemListar;
	private JMenuItem itemModificar;
	private JMenuItem itemEliminar;
	private JMenuItem itemVender;
	private JMenuItem itemDescuentos;
	private JMenuItem itemObsequios;
	private JMenuItem itemAcerca;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Tienda frame = new Tienda();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public Tienda() {
		
		setResizable(false);
		setTitle(nombreTienda);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 620, 400);
		setLocationRelativeTo(null);

		JMenuBar menuBar = new JMenuBar();
		setJMenuBar(menuBar);

		JMenu mnArchivo = new JMenu("Archivo");
		mnArchivo.setBackground(new Color(223, 159, 40));
		mnArchivo.setFont(new Font("Segoe UI", Font.BOLD, 12));
		mnArchivo.setForeground(new Color(113, 80, 17));
		menuBar.add(mnArchivo);

		itemSalir = new JMenuItem("Salir");
		itemSalir.setFont(new Font("Segoe UI", Font.BOLD, 12));
		itemSalir.setForeground(new Color(113, 80, 17));
		itemSalir.addActionListener(this);
		mnArchivo.add(itemSalir);

		JMenu mnMantenimiento = new JMenu("Mantenimiento");
		mnMantenimiento.setForeground(new Color(113, 80, 17));
		mnMantenimiento.setFont(new Font("Segoe UI", Font.BOLD, 12));
		menuBar.add(mnMantenimiento);

		itemRegistrar = new JMenuItem("Registrar cafetera");
		itemRegistrar.setForeground(new Color(113, 80, 17));
		itemRegistrar.setFont(new Font("Segoe UI", Font.BOLD, 12));
		itemRegistrar.addActionListener(this);
		mnMantenimiento.add(itemRegistrar);

		itemConsultar = new JMenuItem("Consultar cafetera");
		itemConsultar.setForeground(new Color(113, 80, 17));
		itemConsultar.setFont(new Font("Segoe UI", Font.BOLD, 12));
		itemConsultar.addActionListener(this);
		mnMantenimiento.add(itemConsultar);

		itemListar = new JMenuItem("Listar cafeteras");
		itemListar.setForeground(new Color(113, 80, 17));
		itemListar.setFont(new Font("Segoe UI", Font.BOLD, 12));
		itemListar.addActionListener(this);
		mnMantenimiento.add(itemListar);

		itemModificar = new JMenuItem("Modificar cafetera");
		itemModificar.setForeground(new Color(113, 80, 17));
		itemModificar.setFont(new Font("Segoe UI", Font.BOLD, 12));
		itemModificar.addActionListener(this);
		mnMantenimiento.add(itemModificar);

		itemEliminar = new JMenuItem("Eliminar cafetera");
		itemEliminar.setForeground(new Color(113, 80, 17));
		itemEliminar.setFont(new Font("Segoe UI", Font.BOLD, 12));
		itemEliminar.addActionListener(this);
		mnMantenimiento.add(itemEliminar);

		JMenu mnVentas = new JMenu("Ventas");
		mnVentas.setFont(new Font("Segoe UI", Font.BOLD, 12));
		mnVentas.setForeground(new Color(113, 80, 17));
		menuBar.add(mnVentas);

		itemVender = new JMenuItem("Vender");
		itemVender.setFont(new Font("Segoe UI", Font.BOLD, 12));
		itemVender.setForeground(new Color(113, 80, 17));
		itemVender.addActionListener(this);
		mnVentas.add(itemVender);

		JMenu mnConfiguracion = new JMenu("Configuracion");
		mnConfiguracion.setFont(new Font("Segoe UI", Font.BOLD, 12));
		mnConfiguracion.setForeground(new Color(113, 80, 17));
		menuBar.add(mnConfiguracion);

		itemDescuentos = new JMenuItem("Configurar descuentos");
		itemDescuentos.setForeground(new Color(113, 80, 17));
		itemDescuentos.setFont(new Font("Segoe UI", Font.BOLD, 12));
		itemDescuentos.addActionListener(this);
		mnConfiguracion.add(itemDescuentos);

		itemObsequios = new JMenuItem("Configurar obsequios");
		itemObsequios.setForeground(new Color(113, 80, 17));
		itemObsequios.setFont(new Font("Segoe UI", Font.BOLD, 12));
		itemObsequios.addActionListener(this);
		mnConfiguracion.add(itemObsequios);

		JMenu mnAyuda = new JMenu("Ayuda");
		mnAyuda.setForeground(new Color(113, 80, 17));
		mnAyuda.setFont(new Font("Segoe UI", Font.BOLD, 12));
		menuBar.add(mnAyuda);

		itemAcerca = new JMenuItem("Acerca de Tienda");
		itemAcerca.setForeground(new Color(113, 80, 17));
		itemAcerca.setFont(new Font("Segoe UI", Font.BOLD, 12));
		itemAcerca.addActionListener(this);
		mnAyuda.add(itemAcerca);

		JPanel contentPane = new JPanel();
		contentPane.setBackground(new Color(249, 237, 215));
		contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Bienvenido Cafeteria - Use el menu superior");
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 12));
		lblNewLabel.setForeground(new Color(113, 80, 17));
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setBounds(158, 233, 295, 34);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("");
		lblNewLabel_1.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_1.setIcon(new ImageIcon(Tienda.class.getResource("/tienda/nunucofee.jpeg")));
		lblNewLabel_1.setBounds(195, 11, 223, 210);
		contentPane.add(lblNewLabel_1);
		
		JPanel panel = new JPanel();
		panel.setBounds(594, 0, 10, 339);
		contentPane.add(panel);
		panel.setBackground(new Color(113, 80, 17));
		
		JPanel panel_1 = new JPanel();
		panel_1.setBackground(new Color(113, 80, 17));
		panel_1.setBounds(0, 0, 10, 339);
		contentPane.add(panel_1);
		
		JPanel panel_1_1 = new JPanel();
		panel_1_1.setBackground(new Color(113, 80, 17));
		panel_1_1.setBounds(0, 329, 604, 10);
		contentPane.add(panel_1_1);
		
		JPanel panel_1_1_1 = new JPanel();
		panel_1_1_1.setBackground(new Color(113, 80, 17));
		panel_1_1_1.setBounds(0, 0, 604, 10);
		contentPane.add(panel_1_1_1);
	}

	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == itemSalir) {
			System.exit(0);
		} else if (e.getSource() == itemRegistrar) {
			new RegistrarCafetera().setVisible(true);
		} else if (e.getSource() == itemConsultar) {
			new ConsultarCafetera().setVisible(true);
		} else if (e.getSource() == itemListar) {
			new ListarCafeteras().setVisible(true);
		} else if (e.getSource() == itemModificar) {
			new ModificarCafetera().setVisible(true);
		} else if (e.getSource() == itemEliminar) {
			new EliminarCafetera().setVisible(true);
		} else if (e.getSource() == itemVender) {
			new Vender().setVisible(true);
		} else if (e.getSource() == itemDescuentos) {
			new ConfigurarDescuentos().setVisible(true);
		} else if (e.getSource() == itemObsequios) {
			new ConfigurarObsequios().setVisible(true);
		} else if (e.getSource() == itemAcerca) {
			new AcercaDeTienda().setVisible(true);
		}
	}
}
