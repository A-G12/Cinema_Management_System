package com.mycompany.proyecto;

import org.junit.jupiter.api.*;
import java.io.File;
import java.util.UUID;
import static org.junit.jupiter.api.Assertions.*;

class FuncionTest {

    private Cine cine;
    private String idMunicipio;

    @BeforeEach
    void setUp() {
        idMunicipio = "JUnit" + UUID.randomUUID().toString().substring(0, 8);
        cine = new Cine("TEST", idMunicipio);
        cine.altaPeliculavisual("Dune", "Villeneuve", "Legendary", 2, 120, 3);
    }

    @AfterEach
    void tearDown() {
        new File("TEST_" + idMunicipio + ".txt").delete();
    }

    @Test
    void crearFuncion() {
        assertTrue(cine.altaHorario("Dune", 1, "01/12/2026", "16:00"));
        Pelicula p = cine.buscarNombre("Dune");
        
        assertEquals(1, p.totalHorarios);
        assertEquals(1, p.horarios[0].sala);
        assertEquals("16:00", p.horarios[0].hora);
        assertEquals("01/12/2026", p.horarios[0].fecha);
    }

    @Test
    void noSeCreaFuncionDePeliculaInexistente() {
        assertFalse(cine.altaHorario("Titanic", 1, "01/12/2026", "16:00"));
    }

    @Test
    void funcionEsPersisteEnArchivo() {
        cine.altaHorario("Dune", 1, "01/12/2026", "16:00");
        Cine recargado = new Cine("TEST", idMunicipio);
        Pelicula p = recargado.buscarNombre("Dune");
        
        assertEquals(1, p.totalHorarios);
        assertEquals("16:00", p.horarios[0].hora);
    }

    @Test
    void editarFuncion() {
        cine.altaHorario("Dune", 1, "01/12/2026", "16:00");
        Pelicula p = cine.buscarNombre("Dune");
        p.horarios[0].hora = "20:00";
        p.horarios[0].sala = 3;
        cine.guardarDatos();

        Cine recargado = new Cine("TEST", idMunicipio);
        Pelicula p2 = recargado.buscarNombre("Dune");
        assertEquals("20:00", p2.horarios[0].hora);
        assertEquals(3, p2.horarios[0].sala);
    }

    @Test
    void borrarFuncion() {
        cine.altaHorario("Dune", 1, "01/12/2026", "12:00");
        cine.altaHorario("Dune", 1, "01/12/2026", "16:00");
        cine.altaHorario("Dune", 1, "01/12/2026", "20:00");

        Pelicula p = cine.buscarNombre("Dune");
        p.eliminarHorario(1); // borra la de las 16:00

        assertEquals(2, p.totalHorarios);
        assertEquals("12:00", p.horarios[0].hora);
        assertEquals("20:00", p.horarios[1].hora);
        assertNull(p.horarios[2]);
    }

    @Test
    void noMasDeDiezFunciones() {
        Pelicula p = cine.buscarNombre("Dune");
        for (int i = 0; i < 10; i++) {
            assertTrue(p.agregarHorario(i + 1, "16:00", "01/12/2026"));
        }
        assertFalse(p.agregarHorario(11, "16:00", "01/12/2026"));
        assertEquals(10, p.totalHorarios);
    }
}
