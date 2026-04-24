package org.example.service;

import org.example.model.Paciente;
import org.example.model.Prioridad;
import org.example.model.SignosVitales;

public class ClasificadorTriaje {

    public Prioridad clasificar(Paciente paciente) {

        if (paciente == null) {
            throw new IllegalArgumentException(
                    "El paciente no puede ser nulo"
            );
        }

        SignosVitales sv = paciente.getSignosVitales();

        int dolor = paciente.getNivelDolor();
        int edad = paciente.getEdad();

        /* ========================
           PRIORIDAD ALTA
           ======================== */

        if (sv.getSaturacionOxigeno() < 90 || sv.getFrecuenciaCardiaca() > 130 ||
                sv.getTemperatura() > 39 || dolor >= 8 || esDolenciaGrave(paciente.getDolencia())) {

            return Prioridad.ALTA;
        }

        /* ========================
           PRIORIDAD MEDIA
           ======================== */

        if (dolor >= 5 || edad >= 70 || sv.getSaturacionOxigeno() < 95 || tieneAntecedentesImportantes(paciente)) {

            return Prioridad.MEDIA;
        }

        /* ========================
           PRIORIDAD BAJA
           ======================== */

        return Prioridad.BAJA;
    }

    /**
     * Evalua si la dolencia es grave.
     */
    private boolean esDolenciaGrave(String dolencia) {

        if (dolencia == null) return false;

        String d = dolencia.toLowerCase();

        return d.contains("trauma") || d.contains("toracico") || d.contains("accidente") || d.contains("respiratoria");
    }

    /**
     * Evalua antecedentes médicos relevantes.
     */
    private boolean tieneAntecedentesImportantes(Paciente p) {

        if (p.getAntecedentes() == null) return false;

        for (String ant : p.getAntecedentes()) {

            String a = ant.toLowerCase();

            if (a.contains("diabetes") || a.contains("hipertension") || a.contains("cancer")) {

                return true;
            }
        }

        return false;
    }

}
