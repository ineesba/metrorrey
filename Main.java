public class Main {
    public static void main(String[] args) {
        Grafo grafo = new Grafo(); //crear el grafo
        grafo.cargarEstaciones(); //llamar al método de cargar estaciones para meter las estaciones en el grafo (nodos)
        grafo.cargarConexiones(); //llamar al método de cargar conexiones para meter las conexiones en el grafo (aristas)
        AEstrella aEstrella = new AEstrella(grafo); //crear el algoritmo con el grafo con sus estaciones y conexiones
        //meter las rutas que se quieran comprobar del modo {"nombre_estacion_origen, nombre_estacion_destino"}
        String[][] rutas = {
                {"Talleres", "Félix U. Gómez"},
                {"Talleres", "Fundadores"},
                {"Alameda", "Santa Lucía"}
        };  //Ruta 1: misma línea (L1 de Talleres a Félix U. Gómez) 
            //Ruta 2: transbordo de Talleres (L1) a Fundadores (L2)
            //Ruta 3: transbordo de Alameda (L2) a Santa Lucía (L3)

        for (String[] ruta : rutas) { //para ver el paso a paso de la ruta (muestra la ruta, el tiempo total, el número de transborods y las estaciones visitadas)
            System.out.println(" - " + ruta[0] + " -> " + ruta[1] + " - ");
            AEstrella.Resultado res = aEstrella.buscar(ruta[0], ruta[1]);
            System.out.println(res == null ? "Sin camino" : res); //si no hay camino entre origen y destino
        }
    }
}