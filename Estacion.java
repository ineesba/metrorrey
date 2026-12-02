import java.util.Objects;
public class Estacion {
    private String id; //id de la estacion (LX_Nombre_estacion) siendo X = {1, 2, 3}
    private String nombre; //nombre que le aparece la usuario (nombre de la estacion)
    private int linea; //linea de la estacion 
    private boolean tieneAscensor; //si tiene ascensor
    private double latitud; //latitud de cada estacion para calcular la heurítica
    private double longitud; //longitud de cada estacion para calcular la herurística 

    //constructor para inicializar
    public Estacion(String id, String nombre, int linea, boolean tieneAscensor, double latitud, double longitud) {
        this.id = id;
        this.nombre = nombre;
        this.linea = linea;
        this.tieneAscensor = tieneAscensor;
        this.latitud = latitud;
        this.longitud = longitud;
    }
    //getters
    public String getId(){
        return id;
    }

    public String getNombre(){
        return nombre;
    }

    public int getLinea(){
        return linea;
    }

    public boolean getTieneAscensor(){
        return tieneAscensor;
    }

    public double getLatitud(){
        return latitud;
    }

    public double getLongitud(){
        return longitud;
    }

    //para ver si dos estaciones son la misma
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Estacion)){ 
            return false;
        }
        Estacion estacion = (Estacion) o;
        return Objects.equals(id, estacion.id);
    }

    @Override
    public String toString() {
        return "L" + linea + "_" + nombre;
    }

    //para que no tengan dos estaciones el mismo id
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}