package admin.MAIN.Objects;
import java.time.LocalDate;
public class Periodo {
    private String titulo;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    public Periodo(){}
    public Periodo(String titulo, LocalDate fechaInicio, LocalDate fechaFin) {
        this.titulo = titulo;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
    }
    public String getTitulo(){
        return titulo;
    }
    public void setTitulo(String titulo){
        this.titulo = titulo;
    }
    public LocalDate getFechaInicio(){
        return fechaInicio;
    }
    public void setFechaInicio(LocalDate fechaInicio){
        this.fechaInicio = fechaInicio;
    }
    public LocalDate getFechaFin(){
        return fechaFin;
    }
    public void setFechaFin(LocalDate fechaFin){
        this.fechaFin = fechaFin;
    }
    @Override
    public String toString() {
        return "Periodo{" +
                "titulo='" + titulo + '\'' +
                ", fechaInicio=" + fechaInicio +
                ", fechaFin=" + fechaFin +
                '}';
    }
}