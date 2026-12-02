package com.mycompany.proyectojenkins;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Pruebas unitarias de MiClase.dia_laboral (Actividad 1.3).
 * Se ha quitado la prueba que fallaba a proposito, porque en integracion
 * continua un test en rojo para el pipeline.
 */
public class MiClaseTest {

    // Dias laborables: deben devolver true

    @Test
    public void testLunes() {
        assertTrue(MiClase.dia_laboral("Lunes"));
    }

    @Test
    public void testMartes() {
        assertTrue(MiClase.dia_laboral("Martes"));
    }

    @Test
    public void testMiercoles() {
        assertTrue(MiClase.dia_laboral("Miercoles"));
    }

    @Test
    public void testJueves() {
        assertTrue(MiClase.dia_laboral("Jueves"));
    }

    @Test
    public void testViernes() {
        assertTrue(MiClase.dia_laboral("Viernes"));
    }

    // Fin de semana: deben devolver false

    @Test
    public void testSabado() {
        assertFalse(MiClase.dia_laboral("Sabado"));
    }

    @Test
    public void testDomingo() {
        assertFalse(MiClase.dia_laboral("Domingo"));
    }

    // Valores que no coinciden con ningun case: entran por default

    @Test
    public void testDiaMalEscrito() {
        assertFalse(MiClase.dia_laboral("Lune"));
        assertFalse(MiClase.dia_laboral("Jueevs"));
    }

    @Test
    public void testMinusculasYMayusculas() {
        assertFalse(MiClase.dia_laboral("lunes"));
        assertFalse(MiClase.dia_laboral("VIERNES"));
    }

    @Test
    public void testConTilde() {
        assertFalse(MiClase.dia_laboral("Miércoles"));
        assertFalse(MiClase.dia_laboral("Sábado"));
    }

    @Test
    public void testValoresNoValidos() {
        assertFalse(MiClase.dia_laboral(""));
        assertFalse(MiClase.dia_laboral("Festivo"));
    }

    // Un switch con String lanza NullPointerException si recibe null

    @Test(expected = NullPointerException.class)
    public void testNulo() {
        MiClase.dia_laboral(null);
    }
}
