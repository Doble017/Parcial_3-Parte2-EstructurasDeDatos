package org.example.model;

public class SignosVitales {

    // Frecuencia cardíaca en latidos por minuto.
    private int frecuenciaCardiaca;

    // Presión arterial en formato sistólica/diastólica.
    // Ejemplo: "120/80"
    private String presionArterial;

    // Saturación de oxígeno en porcentaje.
    private int saturacionOxigeno;

    // Temperatura corporal en grados Celsius.
    private double temperatura;

    /**
     * Constructor vacio requerido para deserialización JSON.
     */
    public SignosVitales() {
    }


    /**
     * Constructor de signos vitales.
     */
    public SignosVitales(int frecuenciaCardiaca,
                         String presionArterial,
                         int saturacionOxigeno,
                         double temperatura) {

        if (frecuenciaCardiaca <= 0) {
            throw new IllegalArgumentException("La frecuencia cardíaca debe ser mayor que cero");
        }

        if (saturacionOxigeno < 0 || saturacionOxigeno > 100) {
            throw new IllegalArgumentException(
                    "La saturación de oxígeno debe estar entre 0 y 100"
            );
        }

        if (temperatura < 30 || temperatura > 45) {
            throw new IllegalArgumentException("Temperatura fuera de rango fisiológico");
        }

        this.frecuenciaCardiaca = frecuenciaCardiaca;
        this.presionArterial = presionArterial;
        this.saturacionOxigeno = saturacionOxigeno;
        this.temperatura = temperatura;
    }

    /* ========================
       GETTERS
       ======================== */

    /**
     * Obtiene la frecuencia cardíaca.
     */
    public int getFrecuenciaCardiaca() {
        return frecuenciaCardiaca;
    }

    /**
     * Obtiene la presión arterial.
     */
    public String getPresionArterial() {
        return presionArterial;
    }

    /**
     * Obtiene la saturación de oxígeno.
     */
    public int getSaturacionOxigeno() {
        return saturacionOxigeno;
    }

    /**
     * Obtiene la temperatura corporal.
     */
    public double getTemperatura() {
        return temperatura;
    }

    /* ========================
           SETTERS PARA JSON
       ======================== */

    /**
     * Setter requerido para deserialización JSON.
     */
    public void setFrecuenciaCardiaca(int frecuenciaCardiaca) {

        if (frecuenciaCardiaca <= 0) {
            throw new IllegalArgumentException("La frecuencia cardíaca debe ser mayor que cero");
        }

        this.frecuenciaCardiaca = frecuenciaCardiaca;
    }

    public void setPresionArterial(String presionArterial) {
        this.presionArterial = presionArterial;
    }

    public void setSaturacionOxigeno(int saturacionOxigeno) {

        if (saturacionOxigeno < 0 || saturacionOxigeno > 100) {
            throw new IllegalArgumentException("La saturación de oxígeno debe estar entre 0 y 100");
        }

        this.saturacionOxigeno = saturacionOxigeno;
    }

    public void setTemperatura(double temperatura) {

        if (temperatura < 30 || temperatura > 45) {
            throw new IllegalArgumentException("Temperatura fuera de rango fisiológico");
        }

        this.temperatura = temperatura;
    }



    /**
     * Representación textual de los signos vitales.
     */
    @Override
    public String toString() {

        return "SignosVitales{" +
                "FC=" + frecuenciaCardiaca +
                ", PA='" + presionArterial + '\'' +
                ", SpO2=" + saturacionOxigeno +
                ", Temp=" + temperatura +
                '}';
    }
}

