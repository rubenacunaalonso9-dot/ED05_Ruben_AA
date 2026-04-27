package org.ed05_1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GestorJuegosTest {
    private GestionJuegos gestion;

    @BeforeEach
    void setUp() {
        gestion = new GestionJuegos();
    }

    // Caso 1: Error por longitudes inválidas
    @Test
    void testLongitudesInvalidas() {
        String[] codigos = {"A", "B"};
        int[] unidades = {1};

        int resultado = gestion.registrarLoteJuegos(codigos, unidades);

        assertEquals(-1, resultado);
    }

    // Caso 2: Cantidad negativa
    @Test
    void testCantidadNegativa() {
        String[] codigos = {"ABC123"};
        int[] unidades = {-5};

        int resultado = gestion.registrarLoteJuegos(codigos, unidades);

        assertEquals(-2, resultado);
    }

    // Caso 3: Exceso de stock
    @Test
    void testExcesoStock() {
        String[] codigos = {"A", "B"};
        int[] unidades = {100, 200};

        // Simulamos que el stock ya está cerca del máximo
        gestion.registrarLoteJuegos(new String[]{"X"}, new int[]{900});

        int resultado = gestion.registrarLoteJuegos(codigos, unidades);

        assertEquals(-3, resultado);
    }

    // Caso 4: Inserción de nuevos juegos
    @Test
    void testInsercionNuevos() {
        String[] codigos = {"ABC123"};
        int[] unidades = {2};

        int resultado = gestion.registrarLoteJuegos(codigos, unidades);

        assertEquals(2, resultado);
    }

    // Caso 5: Actualización de juegos existentes
    @Test
    void testActualizarExistente() {
        gestion.registrarLoteJuegos(new String[]{"ABC123"}, new int[]{5});

        String[] codigos = {"ABC123"};
        int[] unidades = {3};

        int resultado = gestion.registrarLoteJuegos(codigos, unidades);

        assertEquals(3, resultado);
    }

    // Caso 6: Mezcla de existentes y nuevos
    @Test
    void testMezclaExistentesYNuevos() {
        gestion.registrarLoteJuegos(new String[]{"A"}, new int[]{2});

        String[] codigos = {"A", "B"};
        int[] unidades = {1, 2};

        int resultado = gestion.registrarLoteJuegos(codigos, unidades);

        assertEquals(3, resultado);
    }

    // Caso 7: Iteración completa válida
    @Test
    void testIteracionCompleta() {
        String[] codigos = {"A", "B", "C"};
        int[] unidades = {1, 2, 3};

        int resultado = gestion.registrarLoteJuegos(codigos, unidades);

        assertEquals(6, resultado);
    }
}
