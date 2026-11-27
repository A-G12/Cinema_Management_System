package com.mycompany.proyecto;

import org.junit.jupiter.api.*;
import java.io.File;
import java.util.UUID;
import static org.junit.jupiter.api.Assertions.*;

class EmpalmeTest {

    private static final String FECHA = "01/12/2026";
    private Cine cine;
    private String idMunicipio;

    @BeforeEach
    void setUp() {
        idMunicipio = "JUnit" + UUID.randomUUID().toString().substring(0, 8);
        cine = new Cine("TEST", idMunicipio);
        cine.altaPeliculavisual("Dune", "Villeneuve", "Legendary", 2, 120, 3);
        cine.altaPeliculavisual("Alien", "Scott", "Fox", 3, 90, 4);
        assertTrue(cine.altaHorario("Dune", 1, FECHA, "16:00"));
    }

    @AfterEach
    void tearDown() {
        new File("TEST_" + idMunicipio + ".txt").delete();
    }

    @Test
    void rechazaMismaSala() {
        assertTrue(cine.solapamiento(1, 90, FECHA, "17:00"));
        assertFalse(cine.altaHorario("Alien", 1, FECHA, "17:00"));
        assertEquals(0, cine.buscarNombre("Alien").totalHorarios);
    }

    @Test
    void rechazaMismaHora() {
        assertFalse(cine.altaHorario("Alien", 1, FECHA, "16:00"));
    }

    @Test
    void rechazaFuncionChocaAntes() {
        // Alien 14:30 + 90 + 30 = 16:30 -> choca con el inicio de Dune
        assertFalse(cine.altaHorario("Alien", 1, FECHA, "14:30"));
    }

    @Test
    void rechazaFuncionPorLosTreinta() {
        // Dune termina a las 18:00, pero la sala esta ocupada hasta las 18:30
        assertFalse(cine.altaHorario("Alien", 1, FECHA, "18:29"));
    }

    @Test
    void aceptaFuncionQueNoSeCruza() {
        assertFalse(cine.solapamiento(1, 90, FECHA, "20:00"));
        assertTrue(cine.altaHorario("Alien", 1, FECHA, "20:00"));
    }

    @Test
    void aceptaFuncionJustoDespuesDeLaLimpieza() {
        assertTrue(cine.altaHorario("Alien", 1, FECHA, "18:30"));
    }

    @Test
    void aceptaFuncionQueTerminaJustoAntes() {
        // Alien 14:00 + 90 + 30 = 16:00 -> justo cuando empieza Dune
        assertTrue(cine.altaHorario("Alien", 1, FECHA, "14:00"));
    }

    @Test
    void aceptaMismoHorarioEnOtraSala() {
        assertTrue(cine.altaHorario("Alien", 2, FECHA, "16:00"));
    }

    @Test
    void aceptaMismoHorarioOtroDia() {
        assertTrue(cine.altaHorario("Alien", 1, "02/12/2026", "16:00"));
    }
}
