package vista;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import modelo.Predio;

public class VentanaPredios extends JFrame {
    private final JButton btnCargar = new JButton("Cargar CSV");
    private final JTextField txtBuscar = new JTextField(18);
    private final JButton btnBuscar = new JButton("Buscar");
    private final JButton btnOrdenarAvaluo = new JButton("Ordenar Avalúo");
    private final JButton btnOrdenarArea = new JButton("Ordenar Área");
    private final JLabel lblResumen = new JLabel("Listo para cargar datos.");

    private final DefaultTableModel modeloTabla;
    private final JTable tabla;

    public VentanaPredios() {
        super("Sistema de Predios");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 480);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(8, 8));

        JPanel panelSuperior = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelSuperior.add(btnCargar);
        panelSuperior.add(new JLabel("Buscar:"));
        panelSuperior.add(txtBuscar);
        panelSuperior.add(btnBuscar);
        panelSuperior.add(btnOrdenarAvaluo);
        panelSuperior.add(btnOrdenarArea);

        String[] columnas = {"ID", "Propietario", "Dirección", "Área (m²)", "Avalúo"};
        modeloTabla = new DefaultTableModel(columnas, 0);
        tabla = new JTable(modeloTabla);

        add(panelSuperior, BorderLayout.NORTH);
        add(new JScrollPane(tabla), BorderLayout.CENTER);
        add(lblResumen, BorderLayout.SOUTH);
    }

    public JButton getBtnCargar() { return btnCargar; }
    public JButton getBtnBuscar() { return btnBuscar; }
    public JButton getBtnOrdenarAvaluo() { return btnOrdenarAvaluo; }
    public JButton getBtnOrdenarArea() { return btnOrdenarArea; }
    public String getTextoBusqueda() { return txtBuscar.getText(); }

    public void mostrarPredios(List<Predio> predios) {
        modeloTabla.setRowCount(0);
        for (int i = 0; i < predios.size(); i++) {
            Predio p = predios.get(i);
            modeloTabla.addRow(new Object[]{
                p.getId(),
                p.getPropietario(),
                p.getDireccion(),
                p.getArea(),
                p.getAvaluo()
            });
        }
    }

    public void actualizarResumen(String texto) {
        lblResumen.setText(texto);
    }

    public void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }
}
