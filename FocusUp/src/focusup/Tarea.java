package focusup;
import java.time.LocalDate;

public class Tarea {
    private String titulo;
    private String descripcion;
    private String materia;
    private LocalDate fecha;
    private String prioridad;   
    private boolean completada;

    public Tarea(String titulo, String descripcion, String materia,LocalDate fecha, String prioridad) {
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.materia = materia;
        this.fecha = fecha;
        this.prioridad = prioridad;
        this.completada = false;
    }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public String getMateria() { return materia; }
    public void setMateria(String materia) { this.materia = materia; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
    public String getPrioridad() { return prioridad; }
    public void setPrioridad(String prioridad) { this.prioridad = prioridad; }
    public boolean isCompletada() { return completada; }
    public void setCompletada(boolean completada) { this.completada = completada; }
}