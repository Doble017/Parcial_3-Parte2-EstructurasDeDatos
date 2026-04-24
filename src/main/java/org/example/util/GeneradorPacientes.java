package org.example.util;

import org.example.model.Paciente;
import org.example.model.SignosVitales;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Genera pacientes aleatorios
 * para simular llegada dinámica.
 */
public class GeneradorPacientes {

    private static int contador = 100;

    private static Random random =
            new Random();

    /**
     * Genera un paciente aleatorio.
     */
    public static Paciente generarPaciente() {

        String id = "PX" + contador++;

        int edad =
                random.nextInt(90) + 1;

        int dolor =
                random.nextInt(10) + 1;

        List<String> antecedentes =
                new ArrayList<>();

        if (random.nextBoolean()) {
            antecedentes.add("hipertension");
        }

        if (random.nextBoolean()) {
            antecedentes.add("diabetes");
        }

        List<String> factores =
                new ArrayList<>();

        if (edad > 70) {
            factores.add("adulto_mayor");
        }

        String dolencia =
                dolor > 7
                        ? "dolor toracico"
                        : "fiebre";

        SignosVitales sv =
                new SignosVitales(
                        60 + random.nextInt(80),
                        "120/80",
                        85 + random.nextInt(15),
                        36 + random.nextDouble() * 3
                );

        return new Paciente(
                id,
                edad,
                antecedentes,
                dolencia,
                sv,
                dolor,
                factores
        );
    }
}