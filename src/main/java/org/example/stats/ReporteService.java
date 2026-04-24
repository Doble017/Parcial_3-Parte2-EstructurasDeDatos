package org.example.stats;

import org.example.model.Paciente;
import org.example.model.Prioridad;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

/**
 * Clase encargada de generar
 * un archivo de reporte final
 * con estadísticas completas.
 */
public class ReporteService {

    private List<Paciente> pacientes;

    /**
     * Constructor del servicio de reporte.
     */
    public ReporteService(List<Paciente> pacientes) {

        if (pacientes == null) {
            throw new IllegalArgumentException(
                    "La lista de pacientes no puede ser nula"
            );
        }

        this.pacientes = pacientes;
    }

    /**
     * Genera el archivo reporte_final.txt
     */
    public void generarReporte() {

        int alta = 0;
        int media = 0;
        int baja = 0;

        long sumaTiempos = 0;
        int pacientesConTiempo = 0;

        Paciente mayorEspera = null;
        long maxTiempo = -1;

        for (Paciente p : pacientes) {

            /* Contador por prioridad */

            if (p.getPrioridad() == Prioridad.ALTA) {
                alta++;
            }

            if (p.getPrioridad() == Prioridad.MEDIA) {
                media++;
            }

            if (p.getPrioridad() == Prioridad.BAJA) {
                baja++;
            }

            /* Cálculo tiempos */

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

        long promedio = 0;

        if (pacientesConTiempo > 0) {

            promedio = sumaTiempos / pacientesConTiempo;
        }

        /* Escritura del archivo */

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("reporte_final.txt"))) {

            writer.write("===== REPORTE FINAL =====\n\n");

            writer.write("Pacientes prioridad ALTA: " + alta + "\n");

            writer.write("Pacientes prioridad MEDIA: " + media + "\n");

            writer.write(
                    "Pacientes prioridad BAJA: " + baja + "\n\n");

            if (mayorEspera != null) {

                writer.write("Paciente con mayor espera: " + mayorEspera.getId() + "\n");

                writer.write("Tiempo máximo de espera: " + maxTiempo + " segundos\n");

                writer.write("Tiempo promedio de espera: " + promedio + " segundos\n\n");
            }

            writer.write("Distribución:\n");

            writer.write("ALTA  | " + generarBarra(alta) + "\n");

            writer.write("MEDIA | " + generarBarra(media) + "\n");

            writer.write("BAJA  | " + generarBarra(baja) + "\n");

            writer.write("\n===== FIN DEL REPORTE =====");

            System.out.println("\nReporte generado: reporte_final.txt");

        } catch (IOException e) {

            System.err.println("Error al generar el reporte: " + e.getMessage()
            );
        }
    }

    /**
     * Genera barra visual.
     */
    private String generarBarra(int cantidad) {

        StringBuilder barra =
                new StringBuilder();

        for (int i = 0; i < cantidad; i++) {

            barra.append("*");
        }

        barra.append(" (" + cantidad + ")");

        return barra.toString();
    }
}