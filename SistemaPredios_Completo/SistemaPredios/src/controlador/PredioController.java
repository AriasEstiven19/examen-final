package controlador;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import modelo.Algoritmos;
import modelo.Predio;
import modelo.PredioDAO;
import vista.VentanaPredios;

public class PredioController {
    private final PredioDAO dao;
    private final Algoritmos algoritmos;
    private final VentanaPredios vista;
    private List<Predio> predios = new ArrayList<>();

    public PredioController(PredioDAO dao, Algoritmos algoritmos, VentanaPredios vista) {
        this.dao = dao;
        this.algoritmos = algoritmos;
        this.vista = vista;
        configurarEventos();
    }

    private void configurarEventos() {
        vista.getBtnCargar().addActionListener(e -> cargarDatos());
        vista.getBtnBuscar().addActionListener(e -> buscarDatos());
        vista.getBtnOrdenarAvaluo().addActionListener(e -> ordenarPorAvaluo());
        vista.getBtnOrdenarArea().addActionListener(e -> ordenarPorArea());
    }

    public void cargarDatos() {
        try {
            predios = dao.cargarPredios();
            vista.mostrarPredios(predios);
            vista.actualizarResumen(String.format("Total predios: %d | Avalúo total: $%.2f",
                    predios.size(), algoritmos.calcularAvaluoTotal(predios)));
        } catch (IOException ex) {
            vista.mostrarError("Error al leer predios.csv: " + ex.getMessage());
        }
    }

    private void buscarDatos() {
        String criterio = vista.getTextoBusqueda();
        List<Predio> filtrados = algoritmos.buscarPorIdOPropietario(predios, criterio);
        vista.mostrarPredios(filtrados);
    }

    private void ordenarPorAvaluo() {
        List<Predio> ordenados = algoritmos.ordenarPorAvaluoDesc(predios);
        vista.mostrarPredios(ordenados);
    }

    private void ordenarPorArea() {
        List<Predio> ordenados = algoritmos.ordenarPorAreaAsc(predios);
        vista.mostrarPredios(ordenados);
    }
}
