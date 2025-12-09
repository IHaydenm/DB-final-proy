package admin.MAIN.Objects;
public class Curso {
    private String clave;
    private int secc;          
    private String titulo;    
    private String prof;      
    private int alumnos;      
    public Curso() {}
    public Curso(String clave, int seccion, String nombre, String profesor, int alumnos) {
        this.clave = clave;
        this.secc = seccion;
        this.titulo = nombre;
        this.prof = profesor;
        this.alumnos = alumnos;
    }
    public Curso(String clave, int secc, String titulo, String prof) {
        this.clave = clave;
        this.secc = secc;
        this.titulo = titulo;
        this.prof = prof;
        this.alumnos = 0;
    }
    public String getClave(){ 
        return clave; 
    }
    public void setClave(String clave){ 
        this.clave = clave;
    }
    public int getSeccion(){ 
        return secc;
    }                
    public void setSeccion(int seccion){ 
        this.secc = seccion; 
    }
    public int getSecc(){ 
        return secc; 
    }
    public void setSecc(int secc){ 
        this.secc = secc; 
    }
    public String getNombre(){ 
        return titulo; 
    }            
    public void setNombre(String nombre){ 
        this.titulo = nombre; 
    }
    public String getTitulo(){ 
        return titulo;

    }
    public void setTitulo(String titulo){
        this.titulo = titulo; 
    }
    public String getProfesor(){ 
        return prof; 
    }         
    public void setProfesor(String profesor){ 
        this.prof = profesor; 
    }
    public String getProf(){
        return prof;
    }
    public void setProf(String prof){
        this.prof = prof; 
    }
    public int getAlumnos(){ 
        return alumnos; 
    }
    public void setAlumnos(int alumnos) { this.alumnos = alumnos; }
    @Override
    public String toString() {
        return "Curso{" +
                "clave='" + clave + '\'' +
                ", seccion=" + secc +
                ", titulo='" + titulo + '\'' +
                ", profesor='" + prof + '\'' +
                ", alumnos=" + alumnos +
                '}';
    }
}
