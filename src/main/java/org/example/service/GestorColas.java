package org.example.service;

import org.example.model.Paciente;
import org.example.model.Prioridad;
import org.example.util.ComparadorPaciente;

import java.util.PriorityQueue;

/**
 * Clase encargada de gestionar las colas
 * de prioridad del sistema hospitalario.
 */
public class GestorColas {

    private PriorityQueue<Paciente> colaAlta;
    private PriorityQueue<Paciente> colaMedia;
    private PriorityQueue<Paciente> colaBaja;

    /**
     * Constructor que inicializa las colas
     * con el comparador de pacientes.
     */
    public GestorColas() {

        ComparadorPaciente comparador =
                new ComparadorPaciente();

        colaAlta = new PriorityQueue<>(comparador);
        colaMedia = new PriorityQueue<>(comparador);
        colaBaja = new PriorityQueue<>(comparador);
    }

    /**
     * Inserta un paciente en la cola correspondiente
     * según su prioridad.
     */
    public void agregarPaciente(Paciente paciente) {

        if (paciente == null) {
            throw new IllegalArgumentException("El paciente no puede ser nulo");
        }

        Prioridad prioridad = paciente.getPrioridad();

        if (prioridad == null) {
            throw new IllegalStateException("Paciente sin prioridad asignada");
        }

        switch (prioridad) {

            case ALTA:
                colaAlta.add(paciente);
                break;

            case MEDIA:
                colaMedia.add(paciente);
                break;

            case BAJA:
                colaBaja.add(paciente);
                break;
        }
    }

    /**
     * Obtiene el siguiente paciente
     * de la cola alta.
     */
    public Paciente atenderAlta() {
        return colaAlta.poll();
    }

    /**
     * Obtiene el siguiente paciente
     * de la cola media.
     */
    public Paciente atenderMedia() {
        return colaMedia.poll();
    }

    /**
     * Obtiene el siguiente paciente
     * de la cola baja.
     */
    public Paciente atenderBaja() {
        return colaBaja.poll();
    }

    /**
     * Verifica si quedan pacientes pendientes.
     */
    public boolean hayPacientesPendientes() {

        return !(colaAlta.isEmpty() &&
                colaMedia.isEmpty() &&
                colaBaja.isEmpty());
    }

    /**
     * Métodos auxiliares útiles para estadísticas.
     */

    public int sizeAlta() {
        return colaAlta.size();
    }

    public int sizeMedia() {
        return colaMedia.size();
    }

    public int sizeBaja() {
        return colaBaja.size();
    }
}