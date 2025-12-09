package admin.MAIN.Objects;
public class Salon {
    private String idSalon;
    private int capacidad;
    private String tipo;
    public Salon() {}

    public Salon(String idSalon, int capacidad, String tipo) {
        this.idSalon = idSalon;
        this.capacidad = capacidad;
        this.tipo = tipo;
    }
    public String getIdSalon(){
        return idSalon;
    }
    public void setIdSalon(String idSalon) {
        this.idSalon = idSalon;
    }
    public int getCapacidad(){
        return capacidad;
    }
    public void setCapacidad(int capacidad){
        this.capacidad = capacidad;
    }
    public String getTipo(){
        return tipo;
    }
    public void setTipo(String tipo){
        this.tipo = tipo;
    }
    @Override
    public String toString() {
        return "Salon{" +
                "idSalon='" + idSalon + '\'' +
                ", capacidad=" + capacidad +
                ", tipo='" + tipo + '\'' +
                '}';
    }
}
