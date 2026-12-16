package tienda;

import java.awt.Color;
import java.awt.Font;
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

public class ConfigurarDescuentos extends JFrame {
    private static final long serialVersionUID = 1L;
    private JTextField txtPorcentaje1;
    private JTextField txtPorcentaje2;
    private JTextField txtPorcentaje3;
    private JTextField txtPorcentaje4;

    public ConfigurarDescuentos() {
        setTitle("Configurar porcentajes de descuento");
        setSize(420, 210);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(null); 
        panel.setBackground(new Color(255, 228, 181));
        panel.setBorder(new EmptyBorder(15, 15, 15, 15));
        setContentPane(panel);

        Font fuenteNegrita = new Font("Tahoma", Font.BOLD, 11);
        Color colorTexto = new Color(139, 69, 19);

        JLabel lbl1 = new JLabel("1 a 5 unidades");
        lbl1.setBounds(20, 20, 120, 22);
        lbl1.setForeground(colorTexto);
        lbl1.setFont(fuenteNegrita);
        panel.add(lbl1);

        txtPorcentaje1 = new JTextField(String.valueOf(Tienda.porcentaje1));
        txtPorcentaje1.setBounds(145, 20, 95, 22);
        aplicarFiltroDecimal(txtPorcentaje1);
        panel.add(txtPorcentaje1);

        JLabel lblSimbolo1 = new JLabel("%");
        lblSimbolo1.setBounds(248, 20, 20, 22);
        lblSimbolo1.setForeground(colorTexto);
        lblSimbolo1.setFont(fuenteNegrita);
        panel.add(lblSimbolo1);

        JLabel lbl2 = new JLabel("6 a 10 unidades");
        lbl2.setBounds(20, 52, 120, 22);
        lbl2.setForeground(colorTexto);
        lbl2.setFont(fuenteNegrita);
        panel.add(lbl2);

        txtPorcentaje2 = new JTextField(String.valueOf(Tienda.porcentaje2));
        txtPorcentaje2.setBounds(145, 52, 95, 22);
        aplicarFiltroDecimal(txtPorcentaje2);
        panel.add(txtPorcentaje2);

        JLabel lblSimbolo2 = new JLabel("%");
        lblSimbolo2.setBounds(248, 52, 20, 22);
        lblSimbolo2.setForeground(colorTexto);
        lblSimbolo2.setFont(fuenteNegrita);
        panel.add(lblSimbolo2);

        JLabel lbl3 = new JLabel("11 a 15 unidades");
        lbl3.setBounds(20, 84, 120, 22);
        lbl3.setForeground(colorTexto);
        lbl3.setFont(fuenteNegrita);
        panel.add(lbl3);

        txtPorcentaje3 = new JTextField(String.valueOf(Tienda.porcentaje3));
        txtPorcentaje3.setBounds(145, 84, 95, 22);
        aplicarFiltroDecimal(txtPorcentaje3);
        panel.add(txtPorcentaje3);

        JLabel lblSimbolo3 = new JLabel("%");
        lblSimbolo3.setBounds(248, 84, 20, 22);
        lblSimbolo3.setForeground(colorTexto);
        lblSimbolo3.setFont(fuenteNegrita);
        panel.add(lblSimbolo3);

        JLabel lbl4 = new JLabel("Más de 15 unidades");
        lbl4.setBounds(20, 116, 125, 22);
        lbl4.setForeground(colorTexto);
        lbl4.setFont(fuenteNegrita);
        panel.add(lbl4);

        txtPorcentaje4 = new JTextField(String.valueOf(Tienda.porcentaje4));
        txtPorcentaje4.setBounds(145, 116, 95, 22);
        aplicarFiltroDecimal(txtPorcentaje4);
        panel.add(txtPorcentaje4);

        JLabel lblSimbolo4 = new JLabel("%");
        lblSimbolo4.setBounds(248, 116, 20, 22);
        lblSimbolo4.setForeground(colorTexto);
        lblSimbolo4.setFont(fuenteNegrita);
        panel.add(lblSimbolo4);

        JButton btnGuardar = new JButton("Guardar");
        btnGuardar.setBounds(290, 20, 95, 25);
        btnGuardar.setFont(fuenteNegrita);
        btnGuardar.setForeground(Color.WHITE);
        btnGuardar.setBackground(new Color(0, 100, 0));
        panel.add(btnGuardar);

        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.setBounds(290, 52, 95, 25);
        btnCancelar.setFont(fuenteNegrita);
        btnCancelar.setForeground(colorTexto);
        btnCancelar.setBackground(new Color(218, 165, 32));
        panel.add(btnCancelar);

        btnGuardar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                guardarDescuentos();
            }
        });

        btnCancelar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
    }

    private void aplicarFiltroDecimal(JTextField campo) {
        campo.addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                String texto = campo.getText();
                if (!Character.isDigit(c) && c != '.') {
                    e.consume();
                } else if (c == '.' && texto.contains(".")) {
                    e.consume();
                }
            }
        });
    }

    private void guardarDescuentos() {
        try {
            double p1 = Double.parseDouble(txtPorcentaje1.getText().trim());
            double p2 = Double.parseDouble(txtPorcentaje2.getText().trim());
            double p3 = Double.parseDouble(txtPorcentaje3.getText().trim());
            double p4 = Double.parseDouble(txtPorcentaje4.getText().trim());

            if (p1 < 0 || p1 > 100 || p2 < 0 || p2 > 100 || p3 < 0 || p3 > 100 || p4 < 0 || p4 > 100) {
                JOptionPane.showMessageDialog(this, "Todos los porcentajes deben estar entre 0 y 100.");
                return;
            }

            Tienda.porcentaje1 = p1;
            Tienda.porcentaje2 = p2;
            Tienda.porcentaje3 = p3;
            Tienda.porcentaje4 = p4;

            JOptionPane.showMessageDialog(this, "Porcentajes de descuento actualizados correctamente.");
            dispose();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingrese valores numéricos válidos en todos los campos.");
        }
    }
}
