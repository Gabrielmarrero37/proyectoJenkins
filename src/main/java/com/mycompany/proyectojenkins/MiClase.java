package com.mycompany.proyectojenkins;

/**
 * Codigo de la Actividad 1.3 (Pruebas Unitarias).
 * Devuelve true si el dia es laboral (de Lunes a Viernes) y false en otro caso.
 */
public class MiClase {

    public static boolean dia_laboral(String dia) {
        switch (dia) {
            case "Lunes":
                return true;
            case "Martes":
                return true;
            case "Miercoles":
                return true;
            case "Jueves":
                return true;
            case "Viernes":
                return true;
            case "Sabado":
                return false;
            case "Domingo":
                return false;
            default:
                return false;
        }
    }
}
