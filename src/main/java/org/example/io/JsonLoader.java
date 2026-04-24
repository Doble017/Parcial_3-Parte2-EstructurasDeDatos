package org.example.io;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.model.Paciente;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase encargada de cargar pacientes
 * desde un archivo JSON.
 */
public class JsonLoader {

    private ObjectMapper mapper;

    /**
     * Constructor del cargador JSON.
     */
    public JsonLoader() {
        mapper = new ObjectMapper();
    }

    /**
     * Carga pacientes desde un archivo JSON
     * ubicado en la carpeta resources.
     *
     * @param nombreArchivo nombre del archivo JSON
     * @return lista de pacientes cargados
     */
    public List<Paciente> cargarPacientes(String nombreArchivo) {

        List<Paciente> pacientes = new ArrayList<>();

        try { InputStream input = getClass().getClassLoader().getResourceAsStream(nombreArchivo);

            if (input == null) {

                throw new RuntimeException("No se encontró el archivo: " + nombreArchivo);
            }

            pacientes = mapper.readValue(input, new TypeReference<List<Paciente>>() {});

        } catch (Exception e) {

            System.err.println("Error cargando pacientes desde JSON: " + e.getMessage());
        }

        return pacientes;
    }
}
