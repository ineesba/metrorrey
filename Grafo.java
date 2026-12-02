import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

public class Grafo {

    private Map<String, Estacion> estaciones; //mapa donde estarán todas las estaciones (nodos)
    private Map<Estacion, List<Conexion>> conexionEstaciones; //mapa donde estarán todas las conexiones (aristas)

    public Grafo(){ //inicializamos los mapas
        this.estaciones = new HashMap<>();
        this.conexionEstaciones= new HashMap<>();
    }

    //creamos todas las estaciones y las metemos en el grafo
    public void cargarEstaciones(){
        //LINEA 1
        meterEstaciones(new Estacion("L1_Talleres", "Talleres", 1, false, 25.7539, -100.3653));
        meterEstaciones(new Estacion("L1_San_Bernabe", "San Bernabé", 1, true, 25.7483, -100.3617));
        meterEstaciones(new Estacion("L1_Unidad_Modelo", "Unidad Modelo", 1, false, 25.7419, -100.3550));
        meterEstaciones(new Estacion("L1_Aztlan", "Aztlán", 1, false, 25.7322, -100.3475));
        meterEstaciones(new Estacion("L1_Penitenciaria", "Penitenciaría", 1, false, 25.7233, -100.3425));
        meterEstaciones(new Estacion("L1_Alfonso_Reyes", "Alfonso Reyes", 1, false, 25.7161, -100.3425));
        meterEstaciones(new Estacion("L1_Mitras", "Mitras", 1, false, 25.7056, -100.3425));
        meterEstaciones(new Estacion("L1_Simon_Bolivar", "Simón Bolivar", 1, false, 25.6988, -100.3430)); 
        meterEstaciones(new Estacion("L1_Hospital", "Hospital", 1, false, 25.6919, -100.3442));
        meterEstaciones(new Estacion("L1_Edison", "Edison", 1, false, 25.6869, -100.3336));
        meterEstaciones(new Estacion("L1_Central", "Central", 1, false, 25.6869, -100.3244));
        meterEstaciones(new Estacion("L1_Cuauhtemoc", "Cuauhtémoc", 1, true, 25.6861, -100.3169));
        meterEstaciones(new Estacion("L1_Del_Golfo", "Del Golfo", 1, false, 25.6851, -100.3066));
        meterEstaciones(new Estacion("L1_Felix_U_Gomez", "Félix U. Gómez", 1, true, 25.6839, -100.2967));
        meterEstaciones(new Estacion("L1_Parque_Fundidora", "Parque Fundidora", 1, false, 25.6836, -100.2881));
        meterEstaciones(new Estacion("L1_Y_Griega", "Y Griega", 1, false, 25.6833, -100.2793));
        meterEstaciones(new Estacion("L1_Eloy_Cavazos", "Eloy Cavazos", 1, false, 25.6800, -100.2642));
        meterEstaciones(new Estacion("L1_Lerdo_De_Tejeda", "Lerdo de Tejeda", 1, false, 25.6797, -100.2528));
        meterEstaciones(new Estacion("L1_Exposicion", "Exposición", 1, false, 25.6794, -100.2456));
        //LÍNEA 2
        meterEstaciones(new Estacion("L2_Sendero", "Sendero", 2, true, 25.7686, -100.2928));
        meterEstaciones(new Estacion("L2_Santiago_Tapia", "Santiago Tapia", 2, true, 25.7593, -100.2957));
        meterEstaciones(new Estacion("L2_San_Nicolas", "San Nicolás", 2, true, 25.7526, -100.2981));
        meterEstaciones(new Estacion("L2_Anahuac", "Anáhuac", 2, true, 25.7403, -100.3025));
        meterEstaciones(new Estacion("L2_Universidad", "Universidad", 2, false, 25.7244, -100.3083));
        meterEstaciones(new Estacion("L2_Niños_Heroes", "Niños Héroes", 2, true, 25.7172, -100.3111));
        meterEstaciones(new Estacion("L2_Regina", "Regina", 2, true, 25.7079, -100.3141));
        meterEstaciones(new Estacion("L2_Gral_Anaya", "Gral. Anaya", 2, false, 25.6969, -100.3167));
        meterEstaciones(new Estacion("L2_Cuauhtemoc", "Cuauhtémoc", 2, true, 25.6861, -100.3169));
        meterEstaciones(new Estacion("L2_Alameda", "Alameda", 2, false, 25.6769, -100.3183));
        meterEstaciones(new Estacion("L2_Fundadores", "Fundadores", 2, true, 25.6727, -100.3197));
        meterEstaciones(new Estacion("L2_Padre_Mier", "Padre Mier", 2, true, 25.6689, -100.3154));
        meterEstaciones(new Estacion("L2_Gral_I_Zaragoza", "Gral I. Zaragoza", 2, true, 25.6678, -100.3103));
        //LÍNEA 3
        meterEstaciones(new Estacion("L3_Gral_I_Zaragoza", "Gral I. Zaragoza", 3, true, 25.6678, -100.3103));
        meterEstaciones(new Estacion("L3_Santa_Lucia", "Santa Lucía", 3, true, 25.6720, -100.3040)); 
        meterEstaciones(new Estacion("L3_Col_Obrera", "Col. Obrera", 3, true, 25.6785, -100.2990)); 
        meterEstaciones(new Estacion("L3_Felix_U_Gomez", "Félix U. Gómez", 3, true, 25.6839, -100.2967));
        meterEstaciones(new Estacion("L3_Metalurgicos", "Metalúrgicos", 3, true, 25.6899, -100.2960));
        meterEstaciones(new Estacion("L3_Col_Moderna", "Col. Moderna", 3, true, 25.7005, -100.2926));
        meterEstaciones(new Estacion("L3_Ruiz_Cortines", "Ruiz Cortines", 3, true, 25.7100, -100.2900)); 
        meterEstaciones(new Estacion("L3_Los_Angeles", "Los Ángeles", 3, true, 25.7200, -100.2870));
        meterEstaciones(new Estacion("L3_Hospital_Metropolitano", "Hospital Metropolitano", 3, true, 25.7290, -100.2830)); 
    } 

    //pone la estación en el mapa de estaciones y crea una lista con sus conexiones
    public void meterEstaciones(Estacion estacion){
        if (estacion == null || estacion.getId() == null){
            throw new IllegalArgumentException("La estacion no puede ser nula");
        }
        estaciones.put(estacion.getId(), estacion);
        conexionEstaciones.putIfAbsent(estacion, new ArrayList<>()); //si no esta ya crea lista con sus conexiones salientes
    }

    //pone la conexión en el mapa de conexiones
    public void meterConexiones(Conexion conexion) {
        if (conexion == null) {
            throw new IllegalArgumentException("La conexion no puede ser nula");
        }
        Estacion origen = conexion.getOrigen(); //obtenemos el origen de la conexión
        Estacion destino = conexion.getDestino(); //su destino
        if (!conexionEstaciones.containsKey(origen) || !conexionEstaciones.containsKey(destino)) {
            throw new IllegalArgumentException("La estación debe de estar en el grafo");
        }
        conexionEstaciones.get(origen).add(conexion); //añade la conexión
    }   

    //creamos todas las conexiones y las metemos en el grafo
    public void cargarConexiones(){
        //LINEA 1
        meterConexiones(new Conexion(estaciones.get("L1_Talleres"), estaciones.get("L1_San_Bernabe"), TipoConexion.VIAJE,2.0 ));
        meterConexiones(new Conexion(estaciones.get("L1_San_Bernabe"), estaciones.get("L1_Talleres"), TipoConexion.VIAJE,3.0 ));
        meterConexiones(new Conexion(estaciones.get("L1_San_Bernabe"), estaciones.get("L1_Unidad_Modelo"), TipoConexion.VIAJE, 2.0));
        meterConexiones(new Conexion(estaciones.get("L1_Unidad_Modelo"), estaciones.get("L1_San_Bernabe"), TipoConexion.VIAJE, 2.0));
        meterConexiones(new Conexion(estaciones.get("L1_Unidad_Modelo"), estaciones.get("L1_Aztlan"), TipoConexion.VIAJE, 2.0));
        meterConexiones(new Conexion(estaciones.get("L1_Aztlan"), estaciones.get("L1_Unidad_Modelo"), TipoConexion.VIAJE, 2.0));
        meterConexiones(new Conexion(estaciones.get("L1_Aztlan"), estaciones.get("L1_Penitenciaria"), TipoConexion.VIAJE, 1.0));
        meterConexiones(new Conexion(estaciones.get("L1_Penitenciaria"), estaciones.get("L1_Aztlan"), TipoConexion.VIAJE, 2.0));
        meterConexiones(new Conexion(estaciones.get("L1_Penitenciaria"), estaciones.get("L1_Alfonso_Reyes"), TipoConexion.VIAJE, 1.0));
        meterConexiones(new Conexion(estaciones.get("L1_Alfonso_Reyes"), estaciones.get("L1_Penitenciaria"), TipoConexion.VIAJE, 1.0));
        meterConexiones(new Conexion(estaciones.get("L1_Alfonso_Reyes"), estaciones.get("L1_Mitras"), TipoConexion.VIAJE, 2.0));
        meterConexiones(new Conexion(estaciones.get("L1_Mitras"), estaciones.get("L1_Alfonso_Reyes"), TipoConexion.VIAJE, 2.0));
        meterConexiones(new Conexion(estaciones.get("L1_Mitras"), estaciones.get("L1_Simon_Bolivar"), TipoConexion.VIAJE, 1.0));
        meterConexiones(new Conexion(estaciones.get("L1_Simon_Bolivar"), estaciones.get("L1_Mitras"), TipoConexion.VIAJE, 2.0));
        meterConexiones(new Conexion(estaciones.get("L1_Simon_Bolivar"), estaciones.get("L1_Hospital"), TipoConexion.VIAJE, 1.0));
        meterConexiones(new Conexion(estaciones.get("L1_Hospital"), estaciones.get("L1_Simon_Bolivar"), TipoConexion.VIAJE, 1.0));
        meterConexiones(new Conexion(estaciones.get("L1_Hospital"), estaciones.get("L1_Edison"), TipoConexion.VIAJE, 2.0));
        meterConexiones(new Conexion(estaciones.get("L1_Edison"), estaciones.get("L1_Hospital"), TipoConexion.VIAJE, 2.0));
        meterConexiones(new Conexion(estaciones.get("L1_Edison"), estaciones.get("L1_Central"), TipoConexion.VIAJE, 1.0));
        meterConexiones(new Conexion(estaciones.get("L1_Central"), estaciones.get("L1_Edison"), TipoConexion.VIAJE, 1.0));
        meterConexiones(new Conexion(estaciones.get("L1_Central"), estaciones.get("L1_Cuauhtemoc"), TipoConexion.VIAJE, 2.0));
        meterConexiones(new Conexion(estaciones.get("L1_Cuauhtemoc"), estaciones.get("L1_Central"), TipoConexion.VIAJE, 2.0));
        meterConexiones(new Conexion(estaciones.get("L1_Cuauhtemoc"), estaciones.get("L1_Del_Golfo"), TipoConexion.VIAJE, 2.0));
        meterConexiones(new Conexion(estaciones.get("L1_Del_Golfo"), estaciones.get("L1_Cuauhtemoc"), TipoConexion.VIAJE, 1.0));
        meterConexiones(new Conexion(estaciones.get("L1_Del_Golfo"), estaciones.get("L1_Felix_U_Gomez"), TipoConexion.VIAJE, 1.0));
        meterConexiones(new Conexion(estaciones.get("L1_Felix_U_Gomez"), estaciones.get("L1_Del_Golfo"), TipoConexion.VIAJE, 1.0));
        meterConexiones(new Conexion(estaciones.get("L1_Felix_U_Gomez"), estaciones.get("L1_Parque_Fundidora"), TipoConexion.VIAJE, 1.0));
        meterConexiones(new Conexion(estaciones.get("L1_Parque_Fundidora"), estaciones.get("L1_Felix_U_Gomez"), TipoConexion.VIAJE, 2.0));
        meterConexiones(new Conexion(estaciones.get("L1_Parque_Fundidora"), estaciones.get("L1_Y_Griega"), TipoConexion.VIAJE, 2.0));
        meterConexiones(new Conexion(estaciones.get("L1_Y_Griega"), estaciones.get("L1_Parque_Fundidora"), TipoConexion.VIAJE, 1.0));
        meterConexiones(new Conexion(estaciones.get("L1_Y_Griega"), estaciones.get("L1_Eloy_Cavazos"), TipoConexion.VIAJE, 2.0));
        meterConexiones(new Conexion(estaciones.get("L1_Eloy_Cavazos"), estaciones.get("L1_Y_Griega"), TipoConexion.VIAJE, 2.0));
        meterConexiones(new Conexion(estaciones.get("L1_Eloy_Cavazos"), estaciones.get("L1_Lerdo_De_Tejeda"), TipoConexion.VIAJE, 2.0));
        meterConexiones(new Conexion(estaciones.get("L1_Lerdo_De_Tejeda"), estaciones.get("L1_Eloy_Cavazos"), TipoConexion.VIAJE, 2.0));
        meterConexiones(new Conexion(estaciones.get("L1_Lerdo_De_Tejeda"), estaciones.get("L1_Exposicion"), TipoConexion.VIAJE, 2.0));
        meterConexiones(new Conexion(estaciones.get("L1_Exposicion"), estaciones.get("L1_Lerdo_De_Tejeda"), TipoConexion.VIAJE, 2.0));
        // LÍNEA 2
        meterConexiones(new Conexion(estaciones.get("L2_Sendero"), estaciones.get("L2_Santiago_Tapia"), TipoConexion.VIAJE, 2.0));
        meterConexiones(new Conexion(estaciones.get("L2_Santiago_Tapia"), estaciones.get("L2_Sendero"), TipoConexion.VIAJE, 2.0));
        meterConexiones(new Conexion(estaciones.get("L2_Santiago_Tapia"), estaciones.get("L2_San_Nicolas"), TipoConexion.VIAJE, 1.0));
        meterConexiones(new Conexion(estaciones.get("L2_San_Nicolas"), estaciones.get("L2_Santiago_Tapia"), TipoConexion.VIAJE, 2.0));
        meterConexiones(new Conexion(estaciones.get("L2_San_Nicolas"), estaciones.get("L2_Anahuac"), TipoConexion.VIAJE, 3.0));
        meterConexiones(new Conexion(estaciones.get("L2_Anahuac"), estaciones.get("L2_San_Nicolas"), TipoConexion.VIAJE, 2.0));
        meterConexiones(new Conexion(estaciones.get("L2_Anahuac"), estaciones.get("L2_Universidad"), TipoConexion.VIAJE, 3.0));
        meterConexiones(new Conexion(estaciones.get("L2_Universidad"), estaciones.get("L2_Anahuac"), TipoConexion.VIAJE, 3.0));
        meterConexiones(new Conexion(estaciones.get("L2_Universidad"), estaciones.get("L2_Niños_Heroes"), TipoConexion.VIAJE, 2.0));
        meterConexiones(new Conexion(estaciones.get("L2_Niños_Heroes"), estaciones.get("L2_Universidad"), TipoConexion.VIAJE, 2.0));
        meterConexiones(new Conexion(estaciones.get("L2_Niños_Heroes"),estaciones.get("L2_Regina"), TipoConexion.VIAJE, 2.0));
        meterConexiones(new Conexion(estaciones.get("L2_Regina"), estaciones.get("L2_Niños_Heroes"), TipoConexion.VIAJE, 1.0));
        meterConexiones(new Conexion(estaciones.get("L2_Regina"), estaciones.get("L2_Gral_Anaya"), TipoConexion.VIAJE, 2.0));
        meterConexiones(new Conexion(estaciones.get("L2_Gral_Anaya"), estaciones.get("L2_Regina"), TipoConexion.VIAJE, 2.0));
        meterConexiones(new Conexion(estaciones.get("L2_Gral_Anaya"), estaciones.get("L2_Cuauhtemoc"), TipoConexion.VIAJE, 2.0));
        meterConexiones(new Conexion(estaciones.get("L2_Cuauhtemoc"), estaciones.get("L2_Gral_Anaya"), TipoConexion.VIAJE, 2.0));
        meterConexiones(new Conexion(estaciones.get("L2_Cuauhtemoc"), estaciones.get("L2_Alameda"), TipoConexion.VIAJE, 1.0));
        meterConexiones(new Conexion(estaciones.get("L2_Alameda"), estaciones.get("L2_Cuauhtemoc"), TipoConexion.VIAJE, 2.0));
        meterConexiones(new Conexion(estaciones.get("L2_Cuauhtemoc"), estaciones.get("L1_Cuauhtemoc"), TipoConexion.TRANSBORDO, 3.5));
        meterConexiones(new Conexion(estaciones.get("L1_Cuauhtemoc"), estaciones.get("L2_Cuauhtemoc"), TipoConexion.TRANSBORDO, 3.5));
        meterConexiones(new Conexion(estaciones.get("L2_Alameda"), estaciones.get("L2_Fundadores"), TipoConexion.VIAJE, 1.0));
        meterConexiones(new Conexion(estaciones.get("L2_Fundadores"), estaciones.get("L2_Alameda"), TipoConexion.VIAJE, 1.0));
        meterConexiones(new Conexion(estaciones.get("L2_Fundadores"), estaciones.get("L2_Padre_Mier"), TipoConexion.VIAJE, 1.0));
        meterConexiones(new Conexion(estaciones.get("L2_Padre_Mier"), estaciones.get("L2_Fundadores"), TipoConexion.VIAJE, 1.0));
        meterConexiones(new Conexion(estaciones.get("L2_Padre_Mier"), estaciones.get("L2_Gral_I_Zaragoza"), TipoConexion.VIAJE, 1.0));
        meterConexiones(new Conexion(estaciones.get("L2_Gral_I_Zaragoza"), estaciones.get("L2_Padre_Mier"), TipoConexion.VIAJE, 1.0));
        //LÍNEA 3
        meterConexiones(new Conexion(estaciones.get("L3_Hospital_Metropolitano"), estaciones.get("L3_Los_Angeles"), TipoConexion.VIAJE, 1.0));
        meterConexiones(new Conexion(estaciones.get("L3_Los_Angeles"), estaciones.get("L3_Hospital_Metropolitano"), TipoConexion.VIAJE, 2.0));
        meterConexiones(new Conexion(estaciones.get("L3_Los_Angeles"), estaciones.get("L3_Ruiz_Cortines"), TipoConexion.VIAJE, 1.0));
        meterConexiones(new Conexion(estaciones.get("L3_Ruiz_Cortines"), estaciones.get("L3_Los_Angeles"), TipoConexion.VIAJE, 1.0));
        meterConexiones(new Conexion(estaciones.get("L3_Ruiz_Cortines"), estaciones.get("L3_Col_Moderna"), TipoConexion.VIAJE, 1.0));
        meterConexiones(new Conexion(estaciones.get("L3_Col_Moderna"), estaciones.get("L3_Ruiz_Cortines"), TipoConexion.VIAJE, 1.0));
        meterConexiones(new Conexion(estaciones.get("L3_Col_Moderna"), estaciones.get("L3_Metalurgicos"), TipoConexion.VIAJE, 2.0));
        meterConexiones(new Conexion(estaciones.get("L3_Metalurgicos"), estaciones.get("L3_Col_Moderna"), TipoConexion.VIAJE, 3.0));
        meterConexiones(new Conexion(estaciones.get("L3_Metalurgicos"), estaciones.get("L3_Felix_U_Gomez"), TipoConexion.VIAJE, 1.0));
        meterConexiones(new Conexion(estaciones.get("L3_Felix_U_Gomez"), estaciones.get("L3_Metalurgicos"), TipoConexion.VIAJE, 1.0));
        meterConexiones(new Conexion(estaciones.get("L3_Felix_U_Gomez"), estaciones.get("L3_Col_Obrera"), TipoConexion.VIAJE, 1.0));
        meterConexiones(new Conexion(estaciones.get("L3_Col_Obrera"), estaciones.get("L3_Felix_U_Gomez"), TipoConexion.VIAJE, 1.0));
        meterConexiones(new Conexion(estaciones.get("L3_Col_Obrera"), estaciones.get("L3_Santa_Lucia"), TipoConexion.VIAJE, 2.0));
        meterConexiones(new Conexion(estaciones.get("L3_Santa_Lucia"), estaciones.get("L3_Col_Obrera"), TipoConexion.VIAJE, 2.0));
        meterConexiones(new Conexion(estaciones.get("L3_Santa_Lucia"), estaciones.get("L3_Gral_I_Zaragoza"), TipoConexion.VIAJE, 2.0));
        meterConexiones(new Conexion(estaciones.get("L3_Gral_I_Zaragoza"), estaciones.get("L3_Santa_Lucia"), TipoConexion.VIAJE, 2.0));
        meterConexiones(new Conexion(estaciones.get("L1_Felix_U_Gomez"), estaciones.get("L3_Felix_U_Gomez"), TipoConexion.TRANSBORDO, 3.5));
        meterConexiones(new Conexion(estaciones.get("L3_Felix_U_Gomez"), estaciones.get("L1_Felix_U_Gomez"), TipoConexion.TRANSBORDO, 3.5));
        meterConexiones(new Conexion(estaciones.get("L2_Gral_I_Zaragoza"), estaciones.get("L3_Gral_I_Zaragoza"), TipoConexion.TRANSBORDO, 4));
        meterConexiones(new Conexion(estaciones.get("L3_Gral_I_Zaragoza"), estaciones.get("L2_Gral_I_Zaragoza"), TipoConexion.TRANSBORDO, 4));
    }

    //Getters
    public Estacion getEstacion(String id) {
        if (id == null) {
           return null;
        }
        return estaciones.get(id);
    }

    public List<Estacion> getEstacionesPorNombre(String nombre) {
        List<Estacion> resultado = new ArrayList<>();
        if (nombre == null) {
            return resultado;
        }
        for (Estacion e : estaciones.values()) {
            if (e.getNombre().equalsIgnoreCase(nombre)) {
                resultado.add(e);
            }
        }
        return resultado;
    }

    public List<Conexion> getConexiones(Estacion estacion) {
        if (estacion == null) {
            return Collections.emptyList();
        }
        List<Conexion> salidas = conexionEstaciones.get(estacion);
        if (salidas == null) {
            return Collections.emptyList();
        }
        return Collections.unmodifiableList(salidas);
    }

    public Collection<Estacion> getTodasEstaciones() {
        return Collections.unmodifiableCollection(estaciones.values());
    }   
}