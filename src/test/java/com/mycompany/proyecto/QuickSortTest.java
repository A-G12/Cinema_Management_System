package com.mycompany.proyecto;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

class QuickSortTest {

    @Test
    void ordenarAscendente() {
        CarteleraGeneral[] a = {
            new CarteleraGeneral("Matrix", 1, "16:00", "01/12/2026"),
            new CarteleraGeneral("Alien", 1, "16:00", "01/12/2026"),
            new CarteleraGeneral("Shrek", 1, "16:00", "01/12/2026"),
            new CarteleraGeneral("Dune", 1, "16:00", "01/12/2026")
        };

        CarteleraGeneral.quicksort(a, 0, a.length - 1, true, false);

        assertEquals("Alien", a[0].nombrePelicula);
        assertEquals("Dune", a[1].nombrePelicula);
        assertEquals("Matrix", a[2].nombrePelicula);
        assertEquals("Shrek", a[3].nombrePelicula);
    }

    @Test
    void ordenaPorTituloDescendente() {
        CarteleraGeneral[] a = {
            new CarteleraGeneral("Matrix", 1, "16:00", "01/12/2026"),
            new CarteleraGeneral("Alien", 1, "16:00", "01/12/2026"),
            new CarteleraGeneral("Shrek", 1, "16:00", "01/12/2026"),
            new CarteleraGeneral("Dune", 1, "16:00", "01/12/2026")
        };

        CarteleraGeneral.quicksort(a, 0, a.length - 1, false, false);

        assertEquals("Shrek", a[0].nombrePelicula);
        assertEquals("Matrix", a[1].nombrePelicula);
        assertEquals("Dune", a[2].nombrePelicula);
        assertEquals("Alien", a[3].nombrePelicula);
    }

    @Test
    void ordenaConTitulosRepetidos() {
        CarteleraGeneral[] a = {
            new CarteleraGeneral("Dune", 1, "20:00", "01/12/2026"),
            new CarteleraGeneral("Alien", 1, "16:00", "01/12/2026"),
            new CarteleraGeneral("Dune", 1, "16:00", "01/12/2026"),
            new CarteleraGeneral("Alien", 1, "18:00", "01/12/2026")
        };

        CarteleraGeneral.quicksort(a, 0, a.length - 1, true, false);

        assertEquals("Alien", a[0].nombrePelicula);
        assertEquals("Alien", a[1].nombrePelicula);
        assertEquals("Dune", a[2].nombrePelicula);
        assertEquals("Dune", a[3].nombrePelicula);
    }

    @Test
    void ordenaPorFechaYHora() {
        CarteleraGeneral[] a = {
            new CarteleraGeneral("C", 1, "16:00", "01/12/2026"),
            new CarteleraGeneral("A", 1, "20:00", "02/11/2026"),
            new CarteleraGeneral("D", 1, "18:30", "01/12/2026"),
            new CarteleraGeneral("B", 1, "09:00", "15/11/2026")
        };

        CarteleraGeneral.quicksort(a, 0, a.length - 1, true, true);

        assertEquals("A", a[0].nombrePelicula);
        assertEquals("B", a[1].nombrePelicula);
        assertEquals("C", a[2].nombrePelicula);
        assertEquals("D", a[3].nombrePelicula);
    }

    @Test
    void ordenaPorFechaDescendente() {
        CarteleraGeneral[] a = {
            new CarteleraGeneral("C", 1, "16:00", "01/12/2026"),
            new CarteleraGeneral("A", 1, "20:00", "02/11/2026"),
            new CarteleraGeneral("D", 1, "18:30", "01/12/2026"),
            new CarteleraGeneral("B", 1, "09:00", "15/11/2026")
        };

        CarteleraGeneral.quicksort(a, 0, a.length - 1, false, true);

        assertEquals("D", a[0].nombrePelicula);
        assertEquals("C", a[1].nombrePelicula);
        assertEquals("B", a[2].nombrePelicula);
        assertEquals("A", a[3].nombrePelicula);
    }
}