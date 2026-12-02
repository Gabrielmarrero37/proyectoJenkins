package com.mycompany.proyectojenkins;

/**
 * Clase principal del proyecto. Muestra por consola si cada dia es laboral.
 */
public class ProyectoJenkins {

    public static void main(String[] args) {
        String[] dias = {"Lunes", "Martes", "Miercoles", "Jueves", "Viernes", "Sabado", "Domingo"};
        for (String dia : dias) {
            System.out.println(dia + " -> laboral: " + MiClase.dia_laboral(dia));
        }
    }
}
