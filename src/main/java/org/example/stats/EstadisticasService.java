package org.example.stats;

import org.example.model.Paciente;
import org.example.model.Prioridad;

import java.util.List;

/**
 * Clase encargada de generar estadísticas
 * al finalizar la simulación.
 */
public class EstadisticasService {

    private List<Paciente> pacientes;

    /**
     * Constructor del servicio estadístico.
     */
    public EstadisticasService(List<Paciente> pacientes) {

        if (pacientes == null) {
            throw new IllegalArgumentException("La lista de pacientes no puede ser nula");
        }

        this.pacientes = pacientes;
    }

    //metodo para una grafica en el reporte
    private String generarBarra(int cantidad) {

        StringBuilder barra =
                new StringBuilder();

        for (int i = 0; i < cantidad; i++) {

            barra.append("*");
        }

        barra.append(" (" + cantidad + ")");

        return barra.toString();
    }

    /**
     * Muestra el resumen general.
     */
    public void mostrarResumen() {

        int alta = 0;
        int media = 0;
        int baja = 0;

        long sumaTiempos = 0;
        int pacientesConTiempo = 0;

        Paciente mayorEspera = null;
        long maxTiempo = -1;

        for (Paciente p : pacientes) {

            /* ========================
               CONTADOR POR PRIORIDAD
               ======================== */

            if (p.getPrioridad() == Prioridad.ALTA) {
                alta++;
            }

            if (p.getPrioridad() == Prioridad.MEDIA) {
                media++;
            }

            if (p.getPrioridad() == Prioridad.BAJA) {
                baja++;
            }

            /* ========================
               TIEMPO DE ESPERA
               ======================== */

            long espera = p.calcularTiempoEspera();

            if (espera >= 0) {

                sumaTiempos += espera;
                pacientesConTiempo++;

                if (espera > maxTiempo) {

                    maxTiempo = espera;
                    mayorEspera = p;
                }
            }
        }

        /* ========================
           MOSTRAR RESULTADOS
           ======================== */

        System.out.println("\n===== ESTADÍSTICAS =====");

        System.out.println("Pacientes prioridad ALTA: " + alta);

        System.out.println("Pacientes prioridad MEDIA: " + media);

        System.out.println("Pacientes prioridad BAJA: " + baja);

        if (mayorEspera != null) {

            System.out.println("\nPaciente con mayor espera: " + mayorEspera.getId());

            System.out.println("Tiempo máximo de espera: " + maxTiempo + " segundos");

            if (pacientesConTiempo > 0) {

                long promedio = sumaTiempos / pacientesConTiempo;

                System.out.println("Tiempo promedio de espera: " + promedio + " segundos");
            }
        }

        /* ========================
           TABLA DE BARRAS
           ======================== */

        System.out.println("\nDistribución:");

        System.out.println(
                "ALTA  | " + generarBarra(alta)
        );

        System.out.println(
                "MEDIA | " + generarBarra(media)
        );

        System.out.println(
                "BAJA  | " + generarBarra(baja)
        );
    }
}