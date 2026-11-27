package com.mycompany.proyecto;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

class BusquedaBinariaTest {

    private ListaPeliculas lista;

    private static Pelicula peli(String nombre) {
        return new Pelicula(nombre, "Director", "Productor", 1, 100, 1);
    }

    @BeforeEach
    void setUp() {
        lista = new ListaPeliculas();
        for (String n : new String[]{"Matrix", "Alien", "Titanic", "Dune", "Shrek", "Spiderman"}) {
            lista.agregar(peli(n));
        }
    }

    @Test
    void encuentraElemento() {
        Pelicula p = lista.busquedaBinaria("Dune");
        assertNotNull(p);
        assertEquals("Dune", p.nombre);
    }

    @Test
    void encuentraPrimeroYUltimoAlfabetico() {
        assertEquals("Alien", lista.busquedaBinaria("Alien").nombre);
        assertEquals("Spiderman", lista.busquedaBinaria("Spiderman").nombre);
    }

    @Test
    void encuentraTodosLosElementos() {
        for (String n : new String[]{"Matrix", "Alien", "Titanic", "Dune", "Shrek", "Spiderman"}) {
            assertNotNull(lista.busquedaBinaria(n), "No encontro " + n);
        }
    }

    @Test
    void ignoraMayusculasYMinusculas() {
        assertNotNull(lista.busquedaBinaria("dUNE"));
    }

    @Test
    void regresaNoEncontrado() {
        assertNull(lista.busquedaBinaria("Avatar"));
        assertNull(lista.busquedaBinaria("Aang"));
        assertNull(lista.busquedaBinaria("Zoolander"));
    }

    @Test
    void noModificaElOrdenDeLaLista() {
        lista.busquedaBinaria("Dune");
        assertEquals("Matrix", lista.cabeza.pelicula.nombre); // La lista queda igual
    }
}
