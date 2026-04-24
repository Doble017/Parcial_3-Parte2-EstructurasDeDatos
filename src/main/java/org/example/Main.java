package org.example;

import org.example.io.JsonLoader;
import org.example.model.Paciente;
import org.example.model.Prioridad;
import org.example.service.ClasificadorTriaje;
import org.example.service.GestorColas;
import org.example.service.AtencionService;
import org.example.stats.EstadisticasService;
import org.example.stats.ReporteService;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        JsonLoader loader = new JsonLoader();
        ClasificadorTriaje clasificador = new ClasificadorTriaje();
        GestorColas gestor = new GestorColas();

        List<Paciente> pacientes =
                loader.cargarPacientes("pacientes.json");

        /* ========================
           CLASIFICACIÓN
           ======================== */

        for (Paciente p : pacientes) {

            Prioridad prioridad = clasificador.clasificar(p);

            p.setPrioridad(prioridad);

            gestor.agregarPaciente(p);
        }



        AtencionService atencion = new AtencionService(gestor);

        System.out.println("\nIniciando atención...\n");

        atencion.iniciarAtencion();

        EstadisticasService estadisticas = new EstadisticasService(atencion.getPacientesAtendidos());

        estadisticas.mostrarResumen();

        ReporteService reporte =
                new ReporteService(atencion.getPacientesAtendidos());

        reporte.generarReporte();

        System.out.println("\nPacientes atendidos: " + atencion.getPacientesAtendidos().size());


        /* ========================
           VERIFICACIÓN
           ======================== */

        System.out.println("Pacientes en colas:");

        System.out.println("Alta: " + gestor.sizeAlta());

        System.out.println("Media: " + gestor.sizeMedia());

        System.out.println("Baja: " + gestor.sizeBaja());
    }
}

