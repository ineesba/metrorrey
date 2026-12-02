//referencias a elementos html
const origen = document.getElementById("origen");
const destino = document.getElementById("destino");
const calcular = document.getElementById("calcular");
const intercambiar = document.getElementById("intercambiar");
const resultado = document.getElementById("resultado");
const limpiar = document.getElementById("limpiar");
const accesible = document.getElementById("accesible");
const mapaMetro = document.getElementById("mapaMetro");
const mostrarL1 = document.getElementById("mostrarL1");
const mostrarL2 = document.getElementById("mostrarL2");
const mostrarL3 = document.getElementById("mostrarL3");
//espacio de nombres svg
const SVG_NS = "http://www.w3.org/2000/svg";
//registro de estaciones dibujadas
const estacionesDibujadas = new Map();


//cálculo y representación de la ruta
calcular.addEventListener("click", async function () {
    //obtención de estaciones seleccionadas
    const estacionOrigen = origen.value;
    const estacionDestino = destino.value;
    const rutaAccesible = false;

    //validación de campos vacíos
    if (estacionOrigen === "" || estacionDestino === "") {
        resultado.innerHTML = "<h2>Aviso</h2><p>Selecciona ambas estaciones</p>";
        return;
    }

    //validación de estaciones distintas
    if (estacionOrigen === estacionDestino) {
        resultado.innerHTML = "<h2>Aviso</h2><p>Ambas estaciones deben de ser distintas</p>";
        return;
    }

    //parámetros de la petición
    const parametros = new URLSearchParams({ origen: estacionOrigen, destino: estacionDestino, accesible: rutaAccesible });

    //petición de ruta al servidor
    try {
        const respuesta = await fetch("http://localhost:8080/ruta?" + parametros.toString());

        //comprobación de la respuesta
        if (!respuesta.ok) {
            throw new Error("Error al calcular la ruta");
        }

        //obtención de la ruta calculada
        const ruta = await respuesta.json();
        //recuento de estaciones sin duplicados
        const numeroEstaciones = new Set(ruta.estaciones.map(estacion => estacion.nombre)).size;

        //generación del resumen del trayecto
        resultado.innerHTML = `
            <h2>Resultado del trayecto</h2>
            <div class="resultado-columnas">
                <div class="resumen-trayecto">
                    <p><strong>Origen:</strong> ${estacionOrigen}</p>
                    <p><strong>Destino:</strong> ${estacionDestino}</p>
                    <p><strong>Tiempo estimado:</strong> ${ruta.tiempoTotal} minutos</p>
                    <p><strong>Transbordos:</strong> ${ruta.transbordos}</p>
                    <p><strong>Estaciones del recorrido:</strong> ${numeroEstaciones}</p>
                </div>
                <div class="detalle-trayecto">
                    <h3>Recorrido</h3>
                </div>
            </div>
        `;

        //resaltado de la ruta en el mapa
        resaltarRuta(ruta);
        //creación del listado del recorrido
        const lista = document.createElement("div");
        lista.classList.add("lista-recorrido");

        //recorrido de las estaciones de la ruta
        for (let i = 0; i < ruta.estaciones.length; i++) {

            const estacion = ruta.estaciones[i];
            const anterior = ruta.estaciones[i - 1];
            const elemento = document.createElement("div");

            elemento.classList.add("estacion-recorrido");
            elemento.classList.add("recorrido-linea" + estacion.linea);

            //detección de transbordos
            if (i > 0 && anterior.nombre === estacion.nombre) {
                const estacionAnterior = lista.lastElementChild;
                estacionAnterior.classList.add("transbordo-recorrido");
                //colores de las líneas
                const colores = { 1: "#ffad29", 2: "#65b558", 3: "#f04b19" };

                //cambio de color en el transbordo
                estacionAnterior.style.setProperty("--color-entrada", colores[anterior.linea]);
                estacionAnterior.style.setProperty("--color-salida", colores[estacion.linea]);

                //creación del aviso de transbordo
                const aviso = document.createElement("div");

                aviso.classList.add("aviso-transbordo");

                aviso.innerHTML = `
                    <span class="insignia-linea" style="background-color: ${colores[anterior.linea]}">
                        Línea ${anterior.linea}
                    </span>
                    <span>→</span>
                    <span class="insignia-linea" style="background-color: ${colores[estacion.linea]}">
                        Línea ${estacion.linea}
                    </span>
                `;

                estacionAnterior.appendChild(aviso);
                continue;
            } else {

                //nombre de la estación
                elemento.textContent = estacion.nombre;
                const circulo = estacionesDibujadas.get(estacion.nombre);

                //indicador de ascensor
                if (circulo && circulo.getAttribute("data-ascensor") === "true") {
                    const iconoAscensor = document.createElement("span");
                    iconoAscensor.classList.add("ascensor-recorrido");
                    iconoAscensor.textContent = "🛗";
                    iconoAscensor.title = "Estación con ascensor";
                    elemento.appendChild(iconoAscensor);
                }

                //identificación del origen
                if (i === 0) {
                    elemento.classList.add("origen-recorrido");
                }

                //identificación del destino
                if (i === ruta.estaciones.length - 1) {
                    elemento.classList.add("destino-recorrido");
                }
            }

            lista.appendChild(elemento);
        }

        //incorporación del listado al resultado
        resultado.querySelector(".detalle-trayecto").appendChild(lista);

        //gestión de errores de cálculo
    } catch (error) {
        console.error(error);
        resultado.innerHTML = "<h2>Error</h2><p>No se ha podido calcular la ruta.</p>";
    }
});

//intercambio de origen y destino
intercambiar.addEventListener("click", function () {
    const auxiliar = origen.value;
    origen.value = destino.value;
    destino.value = auxiliar;
    actualizarSeleccion();
});

//restablecimiento de la selección
limpiar.addEventListener("click", function () {
    origen.value = "";
    destino.value = "";
    accesible.checked = false;
    mapaMetro.classList.remove("mostrar-ascensores");
    resultado.classList.remove("mostrar-ascensores");
    actualizarSeleccion();
});

//visualización de ascensores
accesible.addEventListener("change", function () {
    mapaMetro.classList.toggle("mostrar-ascensores", accesible.checked);
    resultado.classList.toggle("mostrar-ascensores", accesible.checked);
});

//selección de estaciones desde el mapa
function seleccionarEstacion(nombre) {
    if (origen.value === "" || destino.value !== "") {
        origen.value = nombre;
        destino.value = "";
    } else if (origen.value !== nombre) {
        destino.value = nombre;
    }

    actualizarSeleccion();
}

//actualización de la selección y del mapa
function actualizarSeleccion() {

    limpiarRuta();
    resultado.innerHTML = "<h2>Resultado del trayecto</h2><p>Todavía no se ha calculado ninguna ruta</p>";

    //colores de origen y destino
    for (const [nombre, circulo] of estacionesDibujadas) {
        if (nombre === origen.value) {
            circulo.setAttribute("fill", "#2563eb");
        } else if (nombre === destino.value) {
            circulo.setAttribute("fill", "#dc2626");
        } else {
            circulo.setAttribute("fill", "white");
        }
    }
}

//detección de cambios en los desplegables
origen.addEventListener("change", actualizarSeleccion);
destino.addEventListener("change", actualizarSeleccion);

//creación de estaciones svg
function crearEstacion(id, x, y, nombre, numeroLinea, tieneAscensor) {
    //detección de estaciones de transbordo
    if (estacionesDibujadas.has(nombre)) {
        //modificación del círculo existente
        const circuloExistente = estacionesDibujadas.get(nombre);

        circuloExistente.setAttribute("r", 12);
        circuloExistente.setAttribute("stroke-width", 4);

        //asociación de líneas al transbordo
        const lineas = circuloExistente.getAttribute("data-lineas");
        const nuevasLineas = lineas + "," + numeroLinea;

        circuloExistente.setAttribute("data-lineas", nuevasLineas);

        const etiquetaExistente = mapaMetro.querySelector(`text[data-nombre="${nombre}"]`);

        etiquetaExistente.setAttribute("data-lineas", nuevasLineas);

        return;
    }
    //creación del círculo de la estación
    const circulo = document.createElementNS(SVG_NS, "circle");
    circulo.setAttribute("r", 8);
    circulo.setAttribute("fill", "white");
    circulo.setAttribute("stroke", "black");
    circulo.setAttribute("stroke-width", 2);
    circulo.setAttribute("cx", x);
    circulo.setAttribute("cy", y);
    circulo.setAttribute("id", id);
    circulo.setAttribute("class", "estacion");
    circulo.setAttribute("data-lineas", numeroLinea);
    circulo.setAttribute("data-ascensor", tieneAscensor);
    mapaMetro.appendChild(circulo);
    estacionesDibujadas.set(nombre, circulo);

    //selección mediante clic
    circulo.addEventListener("click", function () {
        seleccionarEstacion(nombre);
    });

    //creación de la etiqueta de la estación
    const etiqueta = document.createElementNS(SVG_NS, "text");
    etiqueta.setAttribute("x", x + 15);
    etiqueta.setAttribute("y", y - 8);
    etiqueta.setAttribute("font-size", 13);
    etiqueta.setAttribute("fill", "#1e293b");
    etiqueta.setAttribute("text-anchor", "start");
    etiqueta.setAttribute("data-lineas", numeroLinea);
    etiqueta.setAttribute("data-nombre", nombre);
    etiqueta.textContent = nombre;
    mapaMetro.appendChild(etiqueta);
}

//creación de conexiones svg
function crearConexion(x1, y1, x2, y2, color, numeroLinea, idOrigen, idDestino) {
    const conexion = document.createElementNS(SVG_NS, "line");
    conexion.setAttribute("x1", x1);
    conexion.setAttribute("y1", y1);
    conexion.setAttribute("x2", x2);
    conexion.setAttribute("y2", y2);
    conexion.setAttribute("stroke", color);
    conexion.setAttribute("stroke-width", 6);
    conexion.setAttribute("stroke-linecap", "round");
    conexion.setAttribute("data-linea", numeroLinea);
    conexion.setAttribute("data-origen", idOrigen);
    conexion.setAttribute("data-destino", idDestino);
    mapaMetro.prepend(conexion);
}

//representación de una línea de metro
function dibujarLinea(estaciones, tramos, xInicial, yInicial, color, numeroLinea) {
    //desplazamientos entre estaciones
    const desplazamientos = [];

    //generación de desplazamientos por tramos
    for (let i = 0; i < tramos.length; i++) {
        for (let j = 0; j < tramos[i].cantidad; j++) {
            desplazamientos.push({
                dx: tramos[i].dx,
                dy: tramos[i].dy
            });
        }
    }

    //coordenadas iniciales
    let x = xInicial;
    let y = yInicial;
    let xAnterior;
    let yAnterior;

    //dibujo de estaciones y conexiones
    for (let i = 0; i < estaciones.length; i++) {
        crearEstacion(estaciones[i].id, x, y, estaciones[i].nombre, numeroLinea, estaciones[i].tieneAscensor);

        if (i > 0) {
            crearConexion(xAnterior, yAnterior, x, y, color, numeroLinea, estaciones[i - 1].id, estaciones[i].id);
        }

        xAnterior = x;
        yAnterior = y;

        //actualización de coordenadas
        if (i < desplazamientos.length) {
            x = x + desplazamientos[i].dx;
            y = y + desplazamientos[i].dy;
        }
    }
}

//carga de estaciones desde el servidor
async function cargarEstaciones() {
    const respuesta = await fetch("http://localhost:8080/estaciones");
    const estaciones = await respuesta.json();
    //eliminación de nombres duplicados
    const nombres = new Set();

    for (const estacion of estaciones) {
        nombres.add(estacion.nombre);
    }

    const nombresOrdenados = Array.from(nombres);

    //ordenación alfabética de estaciones
    nombresOrdenados.sort((a, b) => a.localeCompare(b, "es"));

    //generación de opciones de los desplegables
    for (const nombre of nombresOrdenados) {
        const opcionOrigen = document.createElement("option");
        opcionOrigen.value = nombre;
        opcionOrigen.textContent = nombre;
        origen.appendChild(opcionOrigen);

        const opcionDestino = document.createElement("option");
        opcionDestino.value = nombre;
        opcionDestino.textContent = nombre;
        destino.appendChild(opcionDestino);
    }

    return estaciones;
}

//carga de conexiones desde el servidor
async function cargarConexiones() {
    const respuesta = await fetch("http://localhost:8080/conexiones");
    const conexiones = await respuesta.json();

    return conexiones;
}

//ordenación de estaciones según el grafo
function ordenarLinea(estaciones, conexiones, numeroLinea) {
    //filtrado de estaciones por línea
    const estacionesLinea = estaciones.filter(estacion => estacion.linea === numeroLinea);

    const idsLinea = estacionesLinea.map(estacion => estacion.id);
    //filtrado de conexiones de viaje
    const conexionesLinea = conexiones.filter(
        conexion => conexion.tipo === "VIAJE" &&
            idsLinea.includes(conexion.origen) &&
            idsLinea.includes(conexion.destino));

    //identificación de estaciones terminales
    const terminales = [];

    for (const estacion of estacionesLinea) {
        const salidas = conexionesLinea.filter(conexion => conexion.origen === estacion.id);

        if (salidas.length === 1) {
            terminales.push(estacion);
        }
    }

    //ordenación de terminales por latitud
    if (numeroLinea === 3) {
        terminales.sort((a, b) => a.latitud - b.latitud);
    } else {
        terminales.sort((a, b) => b.latitud - a.latitud);
    }

    //selección de la terminal inicial
    const estacionInicial = terminales[0];

    //registro de estaciones ordenadas y visitadas
    const estacionesOrdenadas = [];
    const visitadas = new Set();

    let estacionActual = estacionInicial;

    //recorrido de la línea desde la terminal
    while (estacionActual) {
        estacionesOrdenadas.push(estacionActual);
        visitadas.add(estacionActual.id);

        //búsqueda de la siguiente estación no visitada
        const siguienteConexion = conexionesLinea.find(
            conexion => conexion.origen === estacionActual.id &&
                !visitadas.has(conexion.destino)
        );

        //fin del recorrido
        if (!siguienteConexion) {
            break;
        }

        estacionActual = estacionesLinea.find(
            estacion => estacion.id === siguienteConexion.destino
        );
    }

    return estacionesOrdenadas;
}

//actualización de líneas visibles
function actualizarLineasVisibles() {
    //obtención de líneas seleccionadas
    const lineasVisibles = [];

    if (mostrarL1.checked) {
        lineasVisibles.push("1");
    }

    if (mostrarL2.checked) {
        lineasVisibles.push("2");
    }

    if (mostrarL3.checked) {
        lineasVisibles.push("3");
    }

    //visibilidad de conexiones
    const conexiones = mapaMetro.querySelectorAll("[data-linea]");

    for (const conexion of conexiones) {
        const linea = conexion.getAttribute("data-linea");

        conexion.style.display = lineasVisibles.includes(linea) ? "" : "none";
    }

    //visibilidad de estaciones y etiquetas
    const elementos = mapaMetro.querySelectorAll("[data-lineas]");

    for (const elemento of elementos) {
        const lineas = elemento.getAttribute("data-lineas").split(",");
        const visible = lineas.some(linea => lineasVisibles.includes(linea));

        elemento.style.display = visible ? "" : "none";
    }
}

//resaltado del trayecto calculado
function resaltarRuta(ruta) {
    //identificación de estaciones del trayecto
    const nombresRuta = new Set(ruta.estaciones.map(estacion => estacion.nombre));

    //resaltado de estaciones
    for (const [nombre, circulo] of estacionesDibujadas) {
        const perteneceRuta = nombresRuta.has(nombre);

        circulo.classList.toggle("atenuado", !perteneceRuta);
        circulo.classList.toggle("estacion-ruta", perteneceRuta);
    }

    //resaltado de etiquetas y ascensores
    const etiquetas = mapaMetro.querySelectorAll("text[data-nombre]");

    for (const etiqueta of etiquetas) {
        const nombre = etiqueta.getAttribute("data-nombre");

        etiqueta.classList.toggle("atenuado", !nombresRuta.has(nombre));
    }

    //registro de conexiones del trayecto
    const conexionesRuta = new Set();

    //identificación de conexiones en ambos sentidos
    for (let i = 0; i < ruta.estaciones.length - 1; i++) {
        const idOrigen = ruta.estaciones[i].id;
        const idDestino = ruta.estaciones[i + 1].id;

        conexionesRuta.add(idOrigen + "|" + idDestino);
        conexionesRuta.add(idDestino + "|" + idOrigen);
    }

    //resaltado de conexiones
    const conexiones = mapaMetro.querySelectorAll("line[data-origen]");

    for (const conexion of conexiones) {
        const idOrigen = conexion.getAttribute("data-origen");
        const idDestino = conexion.getAttribute("data-destino");

        const perteneceRuta = conexionesRuta.has(idOrigen + "|" + idDestino);

        conexion.classList.toggle("atenuado", !perteneceRuta);
        conexion.classList.toggle("conexion-ruta", perteneceRuta);
    }
}

//eliminación del resaltado del trayecto
function limpiarRuta() {
    const elementos = mapaMetro.querySelectorAll(".atenuado, .conexion-ruta, .estacion-ruta");

    for (const elemento of elementos) {
        elemento.classList.remove("atenuado", "conexion-ruta", "estacion-ruta");
    }
}

//creación de símbolos de ascensor
function crearSimbolosAscensor() {
    for (const [nombre, circulo] of estacionesDibujadas) {

        //comprobación de disponibilidad de ascensor
        if (circulo.getAttribute("data-ascensor") === "true") {

            //obtención de coordenadas de la estación
            const x = Number(circulo.getAttribute("cx"));
            const y = Number(circulo.getAttribute("cy"));

            //creación del símbolo svg
            const simbolo = document.createElementNS(SVG_NS, "text");

            simbolo.setAttribute("x", x - 25);
            simbolo.setAttribute("y", y - 12);
            simbolo.setAttribute("class", "simbolo-ascensor-mapa");
            simbolo.setAttribute("data-nombre", nombre);
            simbolo.setAttribute("data-lineas", circulo.getAttribute("data-lineas"));

            simbolo.textContent = "🛗";

            mapaMetro.appendChild(simbolo);
        }
    }
}

//inicialización del mapa interactivo
async function inicializarMapa() {
    //carga de datos del grafo
    const estaciones = await cargarEstaciones();
    const conexiones = await cargarConexiones();

    //ordenación de las tres líneas
    const linea1 = ordenarLinea(estaciones, conexiones, 1);
    const linea2 = ordenarLinea(estaciones, conexiones, 2);
    const linea3 = ordenarLinea(estaciones, conexiones, 3);

    //distribución gráfica de la línea 1
    const tramosL1 = [
        { cantidad: 4, dx: 71, dy: 71 },
        { cantidad: 4, dx: 0, dy: 100 },
        { cantidad: 3, dx: 100, dy: 0 },
        { cantidad: 7, dx: 98, dy: 20 }
    ];
    dibujarLinea(linea1, tramosL1, 100, 100, "#ffad29", 1);

    //distribución gráfica de la línea 2
    const tramosL2 = [
        { cantidad: 8, dx: 0, dy: 80 },
        { cantidad: 2, dx: 0, dy: 140 },
        { cantidad: 2, dx: 100, dy: 0 }
    ];
    dibujarLinea(linea2, tramosL2, 684, 144, "#65b558", 2);

    //distribución gráfica de la línea 3
    const tramosL3 = [
        { cantidad: 3, dx: -4 / 3, dy: -80 },
        { cantidad: 5, dx: 50, dy: -87 }
    ];
    dibujarLinea(linea3, tramosL3, 884, 1064, "#f04b19", 3);

    //incorporación de ascensores al mapa
    crearSimbolosAscensor();
    //aplicación de filtros iniciales
    actualizarLineasVisibles();
}

//inicio de la aplicación
inicializarMapa();
//detección de cambios en los filtros
mostrarL1.addEventListener("change", actualizarLineasVisibles);
mostrarL2.addEventListener("change", actualizarLineasVisibles);
mostrarL3.addEventListener("change", actualizarLineasVisibles);