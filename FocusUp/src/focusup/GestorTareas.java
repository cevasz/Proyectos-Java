package focusup;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class GestorTareas {

    private final List<Tarea> tareas = new ArrayList<>();

    public void agregar(Tarea t) {
        tareas.add(t);
    }

    public void eliminar(Tarea t) {
        tareas.remove(t);
    }

    public List<Tarea> getTareas() {
        return tareas;
    }

    public List<Tarea> ordenadasPorFecha() {
        List<Tarea> copia = new ArrayList<>(tareas);
        copia.sort(Comparator.comparing(Tarea::getFecha));
        return copia;
    }

    public int total() {
        return tareas.size();
    }

    public int completadas() {
        int n = 0;

        for (Tarea t : tareas) {
            if (t.isCompletada()) {
                n++;
            }
        }

        return n;
    }

    public int pendientes() {
        return total() - completadas();
    }

    public int progreso() {
        if (total() == 0) {
            return 0;
        }

        return completadas() * 100 / total();
    }

    public List<Tarea> obtenerProximas() {
        List<Tarea> proximas = new ArrayList<>();

        LocalDate limite = LocalDate.now().plusDays(7);

        for (Tarea t : tareas) {
            if (!t.isCompletada()
                    && !t.getFecha().isAfter(limite)) {
                proximas.add(t);
            }
        }

        proximas.sort(
            (a, b) -> a.getFecha().compareTo(b.getFecha())
        );

        return proximas;
    }
}