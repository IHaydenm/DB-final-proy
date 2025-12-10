package admin.MAIN.Objects;

import java.time.LocalDateTime;

public class Reservacion {
    private static long nextId = 60;
    public static long generateId() {
        return nextId++;
    }
    private long id;
    private String idSalon;
    private String nombre;
    private LocalDateTime Fecha;
    private int duracion;

    public Reservacion() {}

    public Reservacion(long id, String idSalon, String nombre, LocalDateTime Fecha, int duracion) {
        this.id = id;
        this.idSalon = idSalon;
        this.nombre = nombre;
        this.Fecha = Fecha;
        this.duracion = duracion;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getIdSalon() {
        return idSalon;
    }

    public void setIdSalon(String idSalon) {
        this.idSalon = idSalon;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public LocalDateTime getFecha() {
        return Fecha;
    }

    public void setFecha(LocalDateTime Fecha) {
        this.Fecha = Fecha;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }
    @Override
    public String toString() {
        return "Reservacion{" +
                "id=" + id +
                ", idSalon='" + idSalon + '\'' +
                ", nombre='" + nombre + '\'' +
                ", fecha=" + Fecha +
                ", duracion=" + duracion +
                '}';
    }
}
