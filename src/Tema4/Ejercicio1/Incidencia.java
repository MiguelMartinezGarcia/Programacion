package Tema4.Ejercicio1;

public class Incidencia {
//ATRIBUTOS--------------------------------------
    private static int contadorIncidencias = 0;
    private static int incidenciasAbiertas = 0;
    private static String PRIORIDAD_POR_DEFECTO = "MEDIA";


    private int id= 0;
    private String descripcion;
    private boolean abierta;
    private Prioridad urgencia;

//CONSTRUCTORES-------------------------------------
    public Incidencia (String descripcion){
        this.descripcion = descripcion;
        this.abierta= true;
        this.urgencia= Prioridad.valueOf(PRIORIDAD_POR_DEFECTO);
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
        return "Incidencia:" +
                "id=" + id +
                ", descripcion='" + descripcion + '\'' +
                ", abierta=" + abierta +
                ", urgencia=" + urgencia;
    }


//METODOS------------------------------------------
    public void cerrar(){
        if (abierta){
            abierta= false;
            incidenciasAbiertas--;
        } else {}
    }
}
