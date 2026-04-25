package org.example.service;

import org.example.model.Paciente;
import org.example.model.Prioridad;
import org.example.util.GeneradorPacientes;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase encargada de simular el proceso
 * de atención de pacientes utilizando
 * el ciclo 3–2–1.
 */
public class AtencionService {

    private GestorColas gestor;

    private List<Paciente> pacientesAtendidos;

    private ClasificadorTriaje clasificador;

    //CONTROL LLEGADA DINAMICA
    private int pacientesGenerados = 0;

    private static final int MAX_PACIENTES_GENERADOS = 10;

    /**
     * Constructor del servicio de atención.
     */
    public AtencionService(GestorColas gestor) {

        if (gestor == null) {throw new IllegalArgumentException("El gestor de colas no puede ser nulo");
        }

        this.gestor = gestor;
        this.pacientesAtendidos = new ArrayList<>();

        this.clasificador =
                new ClasificadorTriaje();
    }

    /**
     * Ejecuta el ciclo completo de atención.
     */
    public void iniciarAtencion() {

        while (gestor.hayPacientesPendientes()) {

            int atendidosAlta = atenderDinamicoAlta(3);

            int atendidosMedia = atenderDinamicoMedia(2);

            int atendidosBaja = atenderDinamicoBaja(1);


        //SI ALGUNA COLA ESTA VACIA, REDISTRIBUIR TURNOS

            int turnosRestantes = (3 - atendidosAlta) + (2 - atendidosMedia) + (1 - atendidosBaja);

            redistribuirTurnos(turnosRestantes);
        }
    }

    /* Metodos dinamicos */

    private int atenderDinamicoAlta(int cantidad) {

        int atendidos = 0;

        for (int i = 0; i < cantidad; i++) {

            Paciente paciente =
                    gestor.atenderAlta();

            if (paciente == null) {
                break;
            }

            registrarAtencion(paciente);
            atendidos++;
        }

        return atendidos;
    }

    private int atenderDinamicoMedia(int cantidad) {

        int atendidos = 0;

        for (int i = 0; i < cantidad; i++) {

            Paciente paciente = gestor.atenderMedia();

            if (paciente == null) {
                break;
            }

            registrarAtencion(paciente);
            atendidos++;
        }

        return atendidos;
    }

    private int atenderDinamicoBaja(int cantidad) {

        int atendidos = 0;

        for (int i = 0; i < cantidad; i++) {

            Paciente paciente =
                    gestor.atenderBaja();

            if (paciente == null) {
                break;
            }

            registrarAtencion(paciente);
            atendidos++;
        }

        return atendidos;
    }

    private void redistribuirTurnos(int turnosRestantes) {

        for (int i = 0; i < turnosRestantes; i++) {

            Paciente paciente = null;

            if (gestor.sizeAlta() > 0) {

                paciente = gestor.atenderAlta();

            } else if (gestor.sizeMedia() > 0) {

                paciente = gestor.atenderMedia();

            } else if (gestor.sizeBaja() > 0) {

                paciente = gestor.atenderBaja();
            }

            if (paciente == null) {
                break;
            }

            registrarAtencion(paciente);
        }
    }


    /**
     * Registra la atención del paciente.
     */
    private void registrarAtencion(Paciente paciente) {

        paciente.setHoraAtencion(LocalDateTime.now());

        pacientesAtendidos.add(paciente);

        System.out.println("Atendiendo paciente: " + paciente.getId() + " | Prioridad: " + paciente.getPrioridad() + " | Hora llegada: " +
                paciente.getHoraLlegada() + " | Hora atención: " + paciente.getHoraAtencion() + " | Tiempo espera: " + paciente.calcularTiempoEspera() + " min");



        /* ========================
               LLEGADA DINÁMICA
           ======================== */

        if (Math.random() < 0.3
                && pacientesGenerados < MAX_PACIENTES_GENERADOS) {

            Paciente nuevo = GeneradorPacientes.generarPaciente();

            System.out.println("Nuevo paciente llega: " + nuevo.getId());

            Prioridad prioridad = clasificador.clasificar(nuevo);

            nuevo.setPrioridad(prioridad);

            gestor.agregarPaciente(nuevo);

            pacientesGenerados++;
        }

        //SIMULACIÓN DE TIEMPO
        try {
            int tiempoAtencion = 30000 + (int)(Math.random() * 30000);

            Thread.sleep(tiempoAtencion);

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Obtiene lista de pacientes atendidos.
     */
    public List<Paciente> getPacientesAtendidos() {
        return pacientesAtendidos;
    }
}