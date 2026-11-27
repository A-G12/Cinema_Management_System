package com.mycompany.proyecto;

import org.junit.jupiter.api.*;
import java.io.File;
import java.util.UUID;
import static org.junit.jupiter.api.Assertions.*;

class PeliculaTest {

    private Cine cine;
    private String idMunicipio;

    @BeforeEach
    void setUp() {
        idMunicipio = "JUnit" + UUID.randomUUID().toString().substring(0, 8);
        cine = new Cine("TEST", idMunicipio);
    }

    @AfterEach
    void tearDown() {
        new File("TEST_" + idMunicipio + ".txt").delete();
    }

    @Test
    void crearPelicula() {
        cine.altaPeliculavisual("Dune", "Villeneuve", "Legendary", 2, 155, 3);

        Pelicula p = cine.buscarNombre("Dune");
        assertNotNull(p);
        assertEquals("Villeneuve", p.director);
        assertEquals(155, p.duracion);
        assertEquals(1, cine.peliculas.tamanio);
    }

    @Test
    void peliculaRepetida() {
        cine.altaPeliculavisual("Dune", "Villeneuve", "Legendary", 2, 155, 3);
        cine.altaPeliculavisual("dune", "Otro", "Otro", 1, 90, 1);

        assertEquals(1, cine.peliculas.tamanio);
        assertEquals("Villeneuve", cine.buscarNombre("Dune").director);
    }

    @Test
    void editarPelicula() {
        cine.altaPeliculavisual("Dune", "Villeneuve", "Legendary", 2, 155, 3);

        Pelicula p = cine.buscarNombre("Dune");
        p.nombre = "Dune: Parte Dos";
        p.duracion = 166;
        p.clasificacion = 3;
        cine.guardarDatos();

        assertNull(cine.buscarNombre("Dune"));
        Pelicula editada = cine.buscarNombre("Dune: Parte Dos");
        assertNotNull(editada);
        assertEquals(166, editada.duracion);
        assertEquals(3, editada.clasificacion);
    }

    @Test
    void guardadoArchivo() {
        cine.altaPeliculavisual("Dune", "Villeneuve", "Legendary", 2, 155, 3);
        Pelicula p = cine.buscarNombre("Dune");
        p.duracion = 166;
        cine.guardarDatos();

        Cine recargado = new Cine("TEST", idMunicipio); // vuelve a leer el .txt
        assertEquals(166, recargado.buscarNombre("Dune").duracion);
    }

    @Test
    void borrarPelicula() {
        cine.altaPeliculavisual("Dune", "Villeneuve", "Legendary", 2, 155, 3);
        cine.bajaPelicula("Dune");

        assertNull(cine.buscarNombre("Dune"));
        assertEquals(0, cine.peliculas.tamanio);
    }

    @Test
    void borradoArchivo() {
        cine.altaPeliculavisual("Dune", "Villeneuve", "Legendary", 2, 155, 3);
        cine.bajaPelicula("Dune");

        Cine recargado = new Cine("TEST", idMunicipio);
        assertNull(recargado.buscarNombre("Dune"));
    }
}
