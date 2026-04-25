package org.example.model;

import java.time.LocalDateTime;
import java.util.List;

public class Paciente {

    //Identificador único del paciente.
    private String id;

    //Edad del paciente.
    private int edad;

    //Lista de antecedentes médicos relevantes  (hipertensión, diabetes, cáncer.)
    private List<String> antecedentes;

    //Dolencia actual del paciente.
    private String dolencia;

    //Signos vitales registrados.
    private SignosVitales signosVitales;

    //Nivel de dolor en escala de 1 a 10.
    private int nivelDolor;

    //Factores sociales relevantes. (embarazada, adulto mayor solo.)
    private List<String> factoresSociales;

    //Prioridad asignada por el sistema.
    private Prioridad prioridad;

    //Hora de llegada del paciente.
    private LocalDateTime horaLlegada;

    //Hora en que el paciente fue atendido.
    private LocalDateTime horaAtencion;


    /**
     * Constructor vacío requerido para deserialización JSON.
     */
    public Paciente() {

        this.horaLlegada = LocalDateTime.now();

    }

    //Constructor principal del paciente.

     //@param id identificador único
     //@param edad edad del paciente
     //@param antecedentes lista de antecedentes
     //@param dolencia tipo de dolencia actual
     //@param signosVitales signos vitales registrados
     //@param nivelDolor escala de dolor (1-10)
     //@param factoresSociales lista de factores sociales

    public Paciente(String id, int edad, List<String> antecedentes,
                    String dolencia, SignosVitales signosVitales,
                    int nivelDolor,
                    List<String> factoresSociales) {

        if (id == null || id.isEmpty()) {
            throw new IllegalArgumentException("El ID del paciente no puede estar vacío");
        }

        if (edad < 0) {
            throw new IllegalArgumentException("La edad no puede ser negativa");
        }

        if (nivelDolor < 1 || nivelDolor > 10) {
            throw new IllegalArgumentException("Nivel de dolor debe estar entre 1 y 10");
        }

        if (signosVitales == null) {
            throw new IllegalArgumentException("Los signos vitales no pueden ser nulos");
        }

        this.id = id;
        this.edad = edad;
        this.antecedentes = antecedentes;
        this.dolencia = dolencia;
        this.signosVitales = signosVitales;
        this.nivelDolor = nivelDolor;
        this.factoresSociales = factoresSociales;

        // Se registra automáticamente la hora de llegada
        this.horaLlegada = LocalDateTime.now();
    }

    /* ========================
       GETTERS
       ======================== */

    public String getId() {
        return id;
    }

    public int getEdad() {
        return edad;
    }

    public List<String> getAntecedentes() {
        return antecedentes;
    }

    public String getDolencia() {
        return dolencia;
    }

    public SignosVitales getSignosVitales() {
        return signosVitales;
    }

    public int getNivelDolor() {
        return nivelDolor;
    }

    public List<String> getFactoresSociales() {
        return factoresSociales;
    }

    public Prioridad getPrioridad() {
        return prioridad;
    }

    public LocalDateTime getHoraLlegada() {
        return horaLlegada;
    }

    public LocalDateTime getHoraAtencion() {
        return horaAtencion;
    }


    /* ========================
   SETTERS PARA JSON
   ======================== */

    /**
     * Setter requerido para deserialización JSON.
     */
    public void setId(String id) {

        if (id == null || id.isEmpty()) {
            throw new IllegalArgumentException("El ID del paciente no puede estar vacío");
        }

        this.id = id;
    }

    public void setEdad(int edad) {

        if (edad < 0) {
            throw new IllegalArgumentException("La edad no puede ser negativa");
        }

        this.edad = edad;
    }

    public void setAntecedentes(List<String> antecedentes) {
        this.antecedentes = antecedentes;
    }

    public void setDolencia(String dolencia) {
        this.dolencia = dolencia;
    }

    public void setSignosVitales(SignosVitales signosVitales) {

        if (signosVitales == null) {
            throw new IllegalArgumentException("Los signos vitales no pueden ser nulos");
        }

        this.signosVitales = signosVitales;
    }

    public void setNivelDolor(int nivelDolor) {

        if (nivelDolor < 1 || nivelDolor > 10) {
            throw new IllegalArgumentException("Nivel de dolor debe estar entre 1 y 10");
        }

        this.nivelDolor = nivelDolor;
    }

    public void setFactoresSociales(List<String> factoresSociales) {
        this.factoresSociales = factoresSociales;
    }

    /* ========================
       SETTERS IMPORTANTES
       ======================== */

    //Asigna la prioridad calculada por el sistema.
    //@param prioridad prioridad médica
    public void setPrioridad(Prioridad prioridad) {

        if (prioridad == null) {
            throw new IllegalArgumentException("La prioridad no puede ser nula");
        }

        this.prioridad = prioridad;
    }

    //Registra la hora en que el pacientefue atendido.
     //@param horaAtencion momento de atención

    public void setHoraAtencion(LocalDateTime horaAtencion) {

        if (horaAtencion == null) {
            throw new IllegalArgumentException("La hora de atención no puede ser nula");
        }

        this.horaAtencion = horaAtencion;
    }

    /* ========================
       MÉTODOS AUXILIARES
       ======================== */

    //Calcula el tiempo de espera del pacienteen minutos.
    //@return minutos de espera o -1 si aún no fue atendido

    public long calcularTiempoEspera() {

        if (horaAtencion == null) {
            return -1;
        }

        return java.time.Duration.between(horaLlegada, horaAtencion).toMinutes();
    }

    //Representación textual del paciente.
    @Override
    public String toString() {

        return "Paciente{" +
                "id='" + id + '\'' +
                ", edad=" + edad +
                ", dolor=" + nivelDolor +
                ", dolencia='" + dolencia + '\'' +
                ", prioridad=" + prioridad +
                '}';
    }
}
