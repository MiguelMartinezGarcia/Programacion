package Tema4.Ejercicio1;

public class Incidencia {
//ATRIBUTOS--------------------------------------
    private static int contadorIncidencias = 0;
    private static int incidenciasAbiertas = 0;
    private static final Prioridad PRIORIDAD_POR_DEFECTO = Prioridad.MEDIA;


    private int id= 0;
    private String descripcion;
    private boolean abierta;
    private Prioridad urgencia;

//CONSTRUCTORES-------------------------------------
    public Incidencia (String descripcion){
        this.descripcion = descripcion;
        this.abierta= true;
        this.urgencia=PRIORIDAD_POR_DEFECTO;
        contadorIncidencias++;
        incidenciasAbiertas++;
        this.id=contadorIncidencias;
    }
    public Incidencia (String descripcion, Prioridad urgencia ){
        this.descripcion = descripcion;
        this.urgencia = urgencia;
        this.abierta= true;
        contadorIncidencias++;
        incidenciasAbiertas++;
        this.id=contadorIncidencias;
    }

//GETTERS Y SETTERS------------------------------------
    public int getId() {
        return id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public boolean isAbierta() {
        return abierta;
    }

    public static int getIncidenciasAbiertas() {
        return incidenciasAbiertas;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setUrgencia(Prioridad urgencia) {
        this.urgencia = urgencia;
    }

//PINTAR EL CONSTRUCTOR------------------------------------


    @Override
    public String toString() {
        final StringBuffer sb = new StringBuffer("Incidencia{");
        sb.append("id=").append(id);
        sb.append(", descripcion='").append(descripcion).append('\'');
        sb.append(", abierta=").append(abierta);
        sb.append(", urgencia=").append(urgencia);
        sb.append('}');
        return sb.toString();
    }

    //METODOS------------------------------------------
    public void cerrar(){
        if (this.abierta){
            this.abierta= false;
            incidenciasAbiertas--;
        }
    }
}
