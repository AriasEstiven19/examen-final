import controlador.PredioController;
import javax.swing.SwingUtilities;
import modelo.Algoritmos;
import modelo.PredioDAO;
import vista.VentanaPredios;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            PredioDAO dao = new PredioDAO("predios.csv");
            Algoritmos algoritmos = new Algoritmos();
            VentanaPredios vista = new VentanaPredios();
            PredioController controller = new PredioController(dao, algoritmos, vista);

            vista.setVisible(true);
            controller.cargarDatos();
        });
    }
}
