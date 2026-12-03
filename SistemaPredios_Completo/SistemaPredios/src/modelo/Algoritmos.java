package modelo;

import java.util.ArrayList;
import java.util.List;

public class Algoritmos {

    public List<Predio> buscarPorIdOPropietario(List<Predio> predios, String criterio) {
        List<Predio> resultados = new ArrayList<>();
        if (criterio == null || criterio.isBlank()) {
            resultados.addAll(predios);
            return resultados;
        }
        String filtro = criterio.trim().toLowerCase();
        for (int i = 0; i < predios.size(); i++) {
            Predio p = predios.get(i);
            if (p.getId().toLowerCase().contains(filtro) ||
                p.getPropietario().toLowerCase().contains(filtro)) {
                resultados.add(p);
            }
        }
        return resultados;
    }

    public List<Predio> ordenarPorAvaluoDesc(List<Predio> predios) {
        List<Predio> copia = new ArrayList<>(predios);
        for (int i = 0; i < copia.size() - 1; i++) {
            for (int j = 0; j < copia.size() - i - 1; j++) {
                if (copia.get(j).getAvaluo() < copia.get(j + 1).getAvaluo()) {
                    Predio temp = copia.get(j);
                    copia.set(j, copia.get(j + 1));
                    copia.set(j + 1, temp);
                }
            }
        }
        return copia;
    }

    public List<Predio> ordenarPorAreaAsc(List<Predio> predios) {
        List<Predio> copia = new ArrayList<>(predios);
        for (int i = 0; i < copia.size() - 1; i++) {
            for (int j = 0; j < copia.size() - i - 1; j++) {
                if (copia.get(j).getArea() > copia.get(j + 1).getArea()) {
                    Predio temp = copia.get(j);
                    copia.set(j, copia.get(j + 1));
                    copia.set(j + 1, temp);
                }
            }
        }
        return copia;
    }

    public double calcularAvaluoTotal(List<Predio> predios) {
        double total = 0.0;
        for (int i = 0; i < predios.size(); i++) {
            total += predios.get(i).getAvaluo();
        }
        return total;
    }
}
