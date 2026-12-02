
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

//comunicación entre java y la interfaz web
public class Servidor {

    public static void main(String[] args) throws IOException {

        //inicialización del grafo y algoritmo a*
        Grafo grafo = new Grafo();
        grafo.cargarEstaciones();
        grafo.cargarConexiones();
        AEstrella aEstrella = new AEstrella(grafo);

        //creación del servidor local
        HttpServer servidor = HttpServer.create(new InetSocketAddress("localhost", 8080), 0);

        //petición de estaciones
        servidor.createContext("/estaciones", intercambio -> {
            StringBuilder json = new StringBuilder();
            json.append("[");

            //conversión de estaciones a json
            for (Estacion estacion : grafo.getTodasEstaciones()) {
                json.append("{");
                json.append("\"id\":\"");
                json.append(estacion.getId());
                json.append("\",");

                json.append("\"nombre\":\"");
                json.append(estacion.getNombre());
                json.append("\",");

                json.append("\"linea\":");
                json.append(estacion.getLinea());
                json.append(",");

                json.append("\"tieneAscensor\":");
                json.append(estacion.getTieneAscensor());
                json.append(",");

                json.append("\"latitud\":");
                json.append(estacion.getLatitud());
                json.append(",");

                json.append("\"longitud\":");
                json.append(estacion.getLongitud());
                json.append("},");
            }

            //eliminación de la última coma
            if (json.length() > 1) {
                json.deleteCharAt(json.length() - 1);
            }

            json.append("]");
            //preparación de la respuesta http
            String respuesta = json.toString();
            byte[] datos = respuesta.getBytes(StandardCharsets.UTF_8);
            intercambio.getResponseHeaders().set("Content-Type", "application/json; charset=UTF-8");
            intercambio.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
            intercambio.sendResponseHeaders(200, datos.length);

            //envío de la respuesta
            try (OutputStream salida = intercambio.getResponseBody()) {
                salida.write(datos);
            }

        });

        //petición de conexiones
        servidor.createContext("/conexiones", intercambio -> {

            StringBuilder json = new StringBuilder();
            json.append("[");

            //conversión de conexiones a json
            for (Estacion estacion : grafo.getTodasEstaciones()) {

                for (Conexion conexion : grafo.getConexiones(estacion)) {

                    json.append("{");
                    json.append("\"origen\":\"");
                    json.append(conexion.getOrigen().getId());
                    json.append("\",");

                    json.append("\"destino\":\"");
                    json.append(conexion.getDestino().getId());
                    json.append("\",");

                    json.append("\"tipo\":\"");
                    json.append(conexion.getTipo());
                    json.append("\",");

                    json.append("\"tiempoBase\":");
                    json.append(conexion.getTiempoBase());
                    json.append("},");

                }
            }
            if (json.length() > 1) {
                json.deleteCharAt(json.length() - 1);
            }

            json.append("]");
            String respuesta = json.toString();
            byte[] datos = respuesta.getBytes(StandardCharsets.UTF_8);

            intercambio.getResponseHeaders().set("Content-Type", "application/json; charset=UTF-8");
            intercambio.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
            intercambio.sendResponseHeaders(200, datos.length);

            try (OutputStream salida = intercambio.getResponseBody()) {
                salida.write(datos);
            }
        });

        //petición de ruta óptima
        servidor.createContext("/ruta", intercambio -> {
            //obtención de parámetros de la petición
            String consulta = intercambio.getRequestURI().getRawQuery();
            Map<String, String> parametros = new HashMap<>();

            //separación y decodificación de parámetros
            if (consulta != null) {
                for (String parametro : consulta.split("&")) {
                    String[] partes = parametro.split("=", 2);

                    if (partes.length == 2) {
                        parametros.put(
                                URLDecoder.decode(partes[0], StandardCharsets.UTF_8),
                                URLDecoder.decode(partes[1], StandardCharsets.UTF_8)
                        );
                    }
                }
            }

            //obtención de origen, destino y preferencia de ascensor
            String nombreOrigen = parametros.get("origen");
            String nombreDestino = parametros.get("destino");
            boolean priorizarAscensor = Boolean.parseBoolean(parametros.get("accesible"));
            //cálculo de la ruta mediante a*
            AEstrella.Resultado ruta = aEstrella.buscar(nombreOrigen, nombreDestino, priorizarAscensor);

            //conversión del resultado a json
            StringBuilder json = new StringBuilder();

            json.append("{");
            json.append("\"tiempoTotal\":");
            json.append(ruta.getTiempoTotal());
            json.append(",");

            json.append("\"transbordos\":");
            json.append(ruta.getNumTransbordos());
            json.append(",");

            json.append("\"nodosExpandidos\":");
            json.append(ruta.getNodosExpandidos());
            json.append(",");
            json.append("\"estaciones\":[");

            //estaciones del recorrido
            for (Estacion estacion : ruta.getEstaciones()) {

                json.append("{");
                json.append("\"id\":\"");
                json.append(estacion.getId());
                json.append("\",");

                json.append("\"nombre\":\"");
                json.append(estacion.getNombre());
                json.append("\",");

                json.append("\"linea\":");
                json.append(estacion.getLinea());
                json.append("},");
            }

            //eliminación de la última coma
            if (!ruta.getEstaciones().isEmpty()) {
                json.deleteCharAt(json.length() - 1);
            }

            json.append("]");
            json.append("}");

            String respuesta = json.toString();
            byte[] datos = respuesta.getBytes(StandardCharsets.UTF_8);

            intercambio.getResponseHeaders().set("Content-Type", "application/json; charset=UTF-8");
            intercambio.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
            intercambio.sendResponseHeaders(200, datos.length);

            try (OutputStream salida = intercambio.getResponseBody()) {
                salida.write(datos);
            }
        });

        //inicio del servidor
        servidor.start();

        System.out.println("Servidor iniciado en http://localhost:8080");
    }
}
