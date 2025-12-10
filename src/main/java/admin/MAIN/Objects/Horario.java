package admin.MAIN.Objects;
public class Horario {
    private static long nextId = 60;
    public static long generateId() {
        return nextId++;
    }
    private long id;
    private String clave;
    private int secc;
    private int diaSem;
    private int hora;
    private int minuto;
    private int duracion;
    private String periodo;
    private int semestre;
    private String idSalon;
    public Horario() {}
    public Horario(long id, String clave, int secc, int diaSem, int hora, int minuto,
                   int duracion, String periodo, int semestre, String idSalon) {
        this.id = id;
        this.clave = clave;
        this.secc = secc;
        this.diaSem = diaSem;
        this.hora = hora;
        this.minuto = minuto;
        this.duracion = duracion;
        this.periodo = periodo;
        this.semestre = semestre;
        this.idSalon = idSalon;
    }
    public long getId(){
        return id;
    }
    public void setId(long id){
        this.id = id;
    }
    public String getClave(){
        return clave;
    }
    public void setClave(String clave){
        this.clave = clave;
    }
    public int getSecc(){
        return secc;
    }
    public void setSecc(int secc){
        this.secc = secc;
    }
    public int getDiaSem(){
        return diaSem;
    }
    public void setDiaSem(int diaSem){
        this.diaSem = diaSem;
    }
    public int getHora(){
        return hora;
    }
    public void setHora(int hora){
        this.hora = hora;
    }
    public int getMinuto(){
        return minuto;
    }
    public void setMinuto(int minuto){
        this.minuto = minuto;
    }
    public int getDuracion(){
        return duracion;
    }
    public void setDuracion(int duracion){
        this.duracion = duracion;
    }
    public String getPeriodo(){
        return periodo;
    }
    public void setPeriodo(String periodo){
        this.periodo = periodo;
    }
    public int getSemestre(){
        return semestre;
    }
    public void setSemestre(int semestre){
        this.semestre = semestre;
    }
    public String getIdSalon(){
        return idSalon;
    }
    public void setIdSalon(String idSalon){
        this.idSalon = idSalon;
    }
    @Override
    public String toString() {
        return "Horario{" +
                "id=" + id +
                ", clave='" + clave + '\'' +
                ", seccion=" + secc +
                ", diaSem=" + diaSem +
                ", hora=" + hora +
                ", minuto=" + minuto +
                ", duracion=" + duracion +
                ", periodo='" + periodo + '\'' +
                ", semestre=" + semestre +
                ", idSalon='" + idSalon + '\'' +
                '}';
    }
}
