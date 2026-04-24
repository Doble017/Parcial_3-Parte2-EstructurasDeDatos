package org.example.util;

import org.example.model.Paciente;

import java.util.Comparator;

/**
 * Comparador de pacientes para determinar
 * el orden dentro de una misma cola de prioridad.

 * Criterios:
 * 1. Mayor nivel de dolor primero
 * 2. Si hay empate, mayor edad primero
 */
public class ComparadorPaciente implements Comparator<Paciente> {

    @Override
    public int compare(Paciente p1, Paciente p2) {

        if (p1 == null || p2 == null) {
            throw new IllegalArgumentException("Los pacientes no pueden ser nulos");
        }

        /* ========================
           CRITERIO 1: DOLOR
           ======================== */

        int comparacionDolor = Integer.compare(p2.getNivelDolor(), p1.getNivelDolor());

        if (comparacionDolor != 0) {

            return comparacionDolor;

        }

        /* ========================
           CRITERIO 2: EDAD
           ======================== */

        return Integer.compare(p2.getEdad(), p1.getEdad());
    }
}