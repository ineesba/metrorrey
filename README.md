# Metrorrey — Búsqueda de rutas con algoritmo A*

## Compilación y ejecución

Para compilar los códigos se debe usar:

```bash
javac -encoding UTF-8 *.java
```

Para ejecutarlos se debe usar:

```bash
java "-Dstdout.encoding=UTF-8" Main
```

## Casos de prueba en `Main`

En el `Main` se encuentran tres casos de prueba. Si se quieren probar más rutas, los pasos son:

1. Crear el grafo llamando a `new Grafo()`:

```java
Grafo grafo = new Grafo();
```

2. Llamar al método `cargarEstaciones` para meterlas en el grafo (nodos):

```java
grafo.cargarEstaciones();
```

3. Llamar al método `cargarConexiones` para meterlas en el grafo (aristas):

```java
grafo.cargarConexiones();
```

4. Crear el algoritmo A* con el grafo completo (estaciones y aristas):

```java
AEstrella aEstrella = new AEstrella(grafo);
```

5. Crear las rutas que se quieran llamando a las estaciones por su nombre de la manera `{"estacion_origen", "estacion_destino"}`:

```java
String[][] rutas = {
        {"Talleres", "Félix U. Gómez"},
        {"Talleres", "Fundadores"},
        {"Alameda", "Santa Lucía"}
};
```

*El nombre de cada estación se puede observar en el segundo parámetro del método `cargarEstaciones` en la clase `Grafo` o en el mapa de la red Metrorrey*

6. Para ver la ruta formada, una opción es:

```java
for (String[] ruta : rutas) { // para ver el paso a paso de la ruta
    System.out.println(" - " + ruta[0] + " -> " + ruta[1] + " - ");
    AEstrella.Resultado res = aEstrella.buscar(ruta[0], ruta[1]); // se debe llamar al método buscar de la clase AEstrella con (origen, destino)
    System.out.println(res == null ? "Sin camino" : res); // si no hay camino entre origen y destino
}
```

Esto devuelve un objeto `Resultado` que muestra la ruta estación a estación desde el origen hasta el destino, el tiempo total de ésta, el número de transbordos y los nodos expandidos.