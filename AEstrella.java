import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;

public class AEstrella {

    private static final double RADIO_TIERRA_KM = 6371.0; //necesario para la heurística 
    private final Grafo grafo;
    private final double velocidadMaxKmMin; //velocidad máxima en km/min del metro

    //constructor
    public AEstrella(Grafo grafo) {
        if (grafo == null) {
            throw new IllegalArgumentException("El grafo no puede ser nulo");
        }
        this.grafo = grafo;
        this.velocidadMaxKmMin = calcularVelocidadMaxima();
    }

    //obtiene la ruta óptima encontrada calculando su tiempo total
    public static class Resultado {
        private final List<Conexion> conexiones;
        private final double tiempoTotal;
        private final int nodosExpandidos;

        //su constructor
        Resultado(List<Conexion> conexiones, double tiempoTotal, int nodosExpandidos) {
            this.conexiones = conexiones;
            this.tiempoTotal = tiempoTotal;
            this.nodosExpandidos = nodosExpandidos;
        }

        //sus getters
        public List<Conexion> getConexiones() { 
            return conexiones; 
        }
        public double getTiempoTotal() { 
            return tiempoTotal; 
        }
        public int getNodosExpandidos() { 
            return nodosExpandidos; 
        }

        //reconstruye la ruta encontrada ordenando las estaciones según las conexiones
        public List<Estacion> getEstaciones() {
            List<Estacion> lista = new ArrayList<>();
            if (!conexiones.isEmpty()) {
                lista.add(conexiones.get(0).getOrigen());
                for (Conexion c : conexiones) {
                    lista.add(c.getDestino());
                }
            }
            return lista;
        }

        //devuelve el número de transbordos de la ruta
        public int getNumTransbordos() {
            int n = 0;
            for (Conexion c : conexiones) {
                if (c.getTipo() == TipoConexion.TRANSBORDO) n++;
            }
            return n;
        }

        @Override
        public String toString() {
            StringBuilder sb = new StringBuilder();
            for (Conexion c : conexiones) {
                sb.append(c.getTipo() == TipoConexion.TRANSBORDO ? "  [transbordo] " : "  ")
                  .append(c.getOrigen()).append(" -> ").append(c.getDestino())
                  .append(" (").append(c.getTiempoBase()).append(" min)\n");
            }
            sb.append(String.format("Total: %.1f min, %d transbordo(s), %d nodos expandidos",
                    tiempoTotal, getNumTransbordos(), nodosExpandidos));
            return sb.toString();
        }
    }

    //nodos ordenados por menor f(n) y desempatando por mayor g(n)
    private static class Nodo implements Comparable<Nodo> {
        final Estacion estacion;
        final double g;
        final double f;

        //su constructor
        Nodo(Estacion estacion, double g, double f) {
            this.estacion = estacion;
            this.g = g;
            this.f = f;
        }

        @Override
        public int compareTo(Nodo otro) {
            int cmp = Double.compare(f, otro.f);
            if (cmp != 0) return cmp;
            return Double.compare(otro.g, g);
        }
    }

    public Resultado buscar(String nombreOrigen, String nombreDestino) {
        return buscar(nombreOrigen, nombreDestino, false); //para priorizar ascensor (al principio false)
    }

    public Resultado buscar(String nombreOrigen, String nombreDestino, boolean priorizarAscensor) {
        //obtenemos todas las estaciones con ese nombre para tener en cuenta los transbordos
        List<Estacion> origenes = grafo.getEstacionesPorNombre(nombreOrigen);
        if (origenes.isEmpty()) {
            throw new IllegalArgumentException("No existe la estación " + nombreOrigen);
        }
        if (grafo.getEstacionesPorNombre(nombreDestino).isEmpty()) {
            throw new IllegalArgumentException("No existe la estación " + nombreDestino);
        }
        return buscar(origenes, nombreDestino, priorizarAscensor);
    }

    public Resultado buscar(Estacion origen, Estacion destino) {
        return buscar(origen, destino, false);
    }

    public Resultado buscar(Estacion origen, Estacion destino, boolean priorizarAscensor) {
        if (origen == null || destino == null) {
            throw new IllegalArgumentException("Origen y destino no pueden ser nulos");
        }
        return buscar(Collections.singletonList(origen), destino.getNombre(), priorizarAscensor);
    }

    //búsqueda A*. Separamos la prioridad (gPrioridad) del tiempo real, sin penalización (tiempoRealHasta)
    private Resultado buscar(List<Estacion> origenes, String nombreDestino, boolean priorizarAscensor) {
        Estacion objetivo = grafo.getEstacionesPorNombre(nombreDestino).get(0);
        PriorityQueue<Nodo> abiertos = new PriorityQueue<>();
        Set<Estacion> cerrados = new HashSet<>();
        Map<Estacion, Double> mejorG = new HashMap<>();
        Map<Estacion, Double> tiempoRealHasta = new HashMap<>(); //Guarda el tiempo sin penalización
        Map<Estacion, Conexion> llegadaPor = new HashMap<>();
        int expandidos = 0;

        //inicializamos la forontera con todos los posibles orígenes 
        for (Estacion o : origenes) {
            mejorG.put(o, 0.0);
            tiempoRealHasta.put(o, 0.0); //tiempo en 0 para cada origen
            abiertos.add(new Nodo(o, 0.0, h(o, objetivo)));
        }

        while (!abiertos.isEmpty()) {
            Nodo actual = abiertos.poll();

            if (cerrados.contains(actual.estacion)) {
                continue; //ignoramos las entradas antiguas si ya ha encontrado un camino mejor
            }

            //al alcanzar la estación destino, devolvemos el tiempo real acumulado
            if (actual.estacion.getNombre().equalsIgnoreCase(nombreDestino)) {
                double tiempoReal = tiempoRealHasta.getOrDefault(actual.estacion, actual.g);
                return new Resultado(reconstruir(actual.estacion, llegadaPor), tiempoReal, expandidos);
            }

            cerrados.add(actual.estacion);
            expandidos++;

            for (Conexion c : grafo.getConexiones(actual.estacion)) {
                Estacion vecino = c.getDestino();
                if (cerrados.contains(vecino)) {
                    continue;
                }
                double gRealNuevo = tiempoRealHasta.getOrDefault(actual.estacion, actual.g) + coste(c); //hasta el vecino
                //solo penalizamos si se busca por prioridad de ascensor, si la conexión es transbordo y ésta no tiene ascensor
                double penalizacionAscensor = (priorizarAscensor && c.getTipo() == TipoConexion.TRANSBORDO && !vecino.getTieneAscensor()) ? 10.0 : 0.0; 
                double gPrioridadNuevo = actual.g + coste(c) + penalizacionAscensor; //coste
                Double gAnterior = mejorG.get(vecino);
                if (gAnterior == null || gPrioridadNuevo < gAnterior) { //comparamos con gPrioridad
                    mejorG.put(vecino, gPrioridadNuevo);
                    tiempoRealHasta.put(vecino, gRealNuevo); //guardar el tiempo sin penalización
                    llegadaPor.put(vecino, c);
                    abiertos.add(new Nodo(vecino, gPrioridadNuevo, gPrioridadNuevo + h(vecino, objetivo)));
                }
            }
        }
        return null;
    }

    //recorre hacia atrás la ruta usando llegadaPor y dandole la vuelta
    private List<Conexion> reconstruir(Estacion fin, Map<Estacion, Conexion> llegadaPor) {
        List<Conexion> camino = new ArrayList<>();
        Conexion c = llegadaPor.get(fin);
        while (c != null) {
            camino.add(c);
            c = llegadaPor.get(c.getOrigen());
        }
        Collections.reverse(camino);
        return camino;
    }

    //coste base en minutos de recorrer una conexión dada 
    protected double coste(Conexion c) {
        return c.getTiempoBase();
    }

    //calculo de la heurística. Calculamos el tmín aproximado en línea recta (espacio/velocidad)
    public double h(Estacion n, Estacion objetivo) {
        if (Double.isInfinite(velocidadMaxKmMin)) {
            return 0.0;
        }
        return distanciaKm(n, objetivo) / velocidadMaxKmMin;
    }

    //calcula la distancia (km) entre estaciones por su latitud y longitud usando Haversine
    public static double distanciaKm(Estacion a, Estacion b) {
        double lat1 = Math.toRadians(a.getLatitud());
        double lat2 = Math.toRadians(b.getLatitud());
        double dLat = lat2 - lat1;
        double dLon = Math.toRadians(b.getLongitud() - a.getLongitud());
        double x = Math.sin(dLat / 2) * Math.sin(dLat / 2)
                 + Math.cos(lat1) * Math.cos(lat2) * Math.sin(dLon / 2) * Math.sin(dLon / 2);
        return 2 * RADIO_TIERRA_KM * Math.asin(Math.sqrt(x));
    }

    //devuelve la velocidad maxima entre conexiones para la admisibilidad
    private double calcularVelocidadMaxima() {
        double vMax = 0.0;
        for (Estacion e : grafo.getTodasEstaciones()) {
            for (Conexion c : grafo.getConexiones(e)) {
                double d = distanciaKm(c.getOrigen(), c.getDestino());
                double t = coste(c);
                if (t <= 0) {
                    if (d > 0) return Double.POSITIVE_INFINITY;
                    continue;
                }
                vMax = Math.max(vMax, d / t);
            }
        }
        return vMax > 0 ? vMax : Double.POSITIVE_INFINITY;
    }

    public double getVelocidadMaxKmMin() {
        return velocidadMaxKmMin;
    }
}
