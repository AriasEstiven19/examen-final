package modelo;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class PredioDAO {
    private final String rutaArchivo;

    public PredioDAO(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
    }

    public List<Predio> cargarPredios() throws IOException {
        List<Predio> lista = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea;
            boolean esEncabezado = true;

            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) continue;
                if (esEncabezado) {
                    esEncabezado = false;
                    continue;
                }

                String[] partes = linea.split("[,;]");
                if (partes.length >= 5) {
                    String id = partes[0].trim();
                    String propietario = partes[1].trim();
                    String direccion = partes[2].trim();
                    double area = parseDoubleSeguro(partes[3]);
                    double avaluo = parseDoubleSeguro(partes[4]);

                    lista.add(new Predio(id, propietario, direccion, area, avaluo));
                }
            }
        }
        return lista;
    }

    private double parseDoubleSeguro(String valor) {
        try {
            return Double.parseDouble(valor.trim().replace(",", "."));
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }
}
