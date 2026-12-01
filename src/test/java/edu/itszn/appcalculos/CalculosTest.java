package edu.itszn.appcalculos;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

public class CalculosTest {

    private static final double DELTA = 0.0001;
    private final Calculos calculos = new Calculos();

    @Test
    public void testSumar1() {
        assertEquals(18, calculos.sumar(new double[]{2, 1, 9, 6}), DELTA);
    }

    @Test
    public void testSumar2() {
        assertEquals(-1.5, calculos.sumar(new double[]{1.5, -4, 1}), DELTA);
    }

    @Test
    public void testSumar3() {
        assertEquals(0, calculos.sumar(new double[]{}), DELTA);
    }

    @Test
    public void testPromediar1() {
        assertEquals(4.5, calculos.promediar(new double[]{2, 1, 9, 6}), DELTA);
    }

    @Test
    public void testPromediar2() {
        assertEquals(-2.5, calculos.promediar(new double[]{-5, 0}), DELTA);
    }

    @Test
    public void testPromediar3() {
        assertThrows(IllegalArgumentException.class,
                () -> calculos.promediar(new double[]{}));
    }

    @Test
    public void testContarExcedentes1() {
        assertEquals(2, calculos.contarExcedentes(new double[]{2, 1, 9, 6}, 5));
    }

    @Test
    public void testContarExcedentes2() {
        // Un valor igual al limite no lo excede
        assertEquals(0, calculos.contarExcedentes(new double[]{5, 5, 5}, 5));
    }

    @Test
    public void testInvertir1() {
        assertArrayEquals(new double[]{6, 9, 1, 2},
                calculos.invertir(new double[]{2, 1, 9, 6}), DELTA);
    }

    @Test
    public void testInvertir2() {
        assertArrayEquals(new double[]{3.5, 2, -1},
                calculos.invertir(new double[]{-1, 2, 3.5}), DELTA);
    }

    @Test
    public void testAbsolutos1() {
        assertArrayEquals(new double[]{2, 3, 4, 5},
                calculos.absolutos(new double[]{2, -3, -4, 5}), DELTA);
    }

    @Test
    public void testAbsolutos2() {
        assertArrayEquals(new double[]{0, 7.25},
                calculos.absolutos(new double[]{0, -7.25}), DELTA);
    }
}
