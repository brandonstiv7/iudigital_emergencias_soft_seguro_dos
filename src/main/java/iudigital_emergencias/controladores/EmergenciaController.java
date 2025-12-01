package iudigital_emergencias.controladores;

import iudigital_emergencias.entidades.Emergencia;
import iudigital_emergencias.servicios.EmergenciaServicio;

import java.util.List;

public class EmergenciaController {

    private final EmergenciaServicio servicio;

    public EmergenciaController(EmergenciaServicio servicio) {
        this.servicio = servicio;
    }

    public Emergencia crear(String descripcion, String nivel, String ubicacion) {
        return servicio.crearEmergencia(descripcion, nivel, ubicacion);
    }

    public List<Emergencia> listar() {
        return servicio.obtenerTodas();
    }

    public boolean eliminar(int id) {
        return servicio.eliminar(id);
    }
}
