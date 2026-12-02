import java.util.Objects;

public class Conexion {
    private final Estacion origen; //desde qué estación quiere ir 
    private final Estacion destino; //hasta qué estación quiere ir
    private final TipoConexion tipo; //viaje o transbordo
    private final double tiempoBase; //en minutos

    //constructor
    public Conexion(Estacion origen, Estacion destino, TipoConexion tipo, double tiempoBase) {
        if (origen == null) {
            throw new IllegalArgumentException("El origen no puede ser nulo");
        }
        if (destino == null) {
            throw new IllegalArgumentException("El destino no puede ser nulo");
        }
        if (tipo == null) {
            throw new IllegalArgumentException("El tipo de conexión no puede ser nulo");
        }
        if (tiempoBase < 0) {
            throw new IllegalArgumentException("El tiempo base debe ser mayor o igual que 0: " + tiempoBase);
        }

        if (tipo == TipoConexion.VIAJE) {
            if (origen.getLinea() != destino.getLinea()) {
                throw new IllegalArgumentException("Un VIAJE debe unir estaciones de la misma línea");
            }
        } else { //TRANSBORDO
            if (!origen.getNombre().equals(destino.getNombre()) || origen.getLinea() == destino.getLinea()) {
                throw new IllegalArgumentException("Un TRANSBORDO debe ser la misma estación en líneas distintas");
            }
        }
        //inicialziamos
        this.origen = origen;
        this.destino = destino;
        this.tipo = tipo;
        this.tiempoBase = tiempoBase;
    }

    // Getters
    public Estacion getOrigen() {
        return origen;
    }

    public Estacion getDestino() {
        return destino;
    }

    public TipoConexion getTipo() {
        return tipo;
    }

    public double getTiempoBase() {
        return tiempoBase;
    }

    // Devuelve la conexión en sentido contrario
    public Conexion inversa() {
        return new Conexion(destino, origen, tipo, tiempoBase);
    }

    // Para comparar dos conexiones
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Conexion)) {
            return false;
        }
        Conexion conexion = (Conexion) o;
        return Double.compare(tiempoBase, conexion.tiempoBase) == 0
                && origen.equals(conexion.origen)
                && destino.equals(conexion.destino)
                && tipo == conexion.tipo;
    }

    @Override
    public int hashCode() {
        return Objects.hash(origen, destino, tipo, tiempoBase);
    }

    @Override
    public String toString() {
        return "Conexion{" + origen + " -> " + destino
                + ", tipo=" + tipo
                + ", tiempoBase=" + tiempoBase + " min}";
    }
}