package iudigital_emergencias.controladores;

import iudigital_emergencias.entidades.Rescatista;
import iudigital_emergencias.servicios.RescatistaServicio;

import java.util.List;

public class RescatistaController {

    private final RescatistaServicio servicio;

    public RescatistaController(RescatistaServicio servicio) {
        this.servicio = servicio;
    }

    public Rescatista crear(String nombre, String rol, int experiencia) {
        return servicio.registrarRescatista(nombre, rol, experiencia);
    }

    public List<Rescatista> listar() {
        return servicio.listarRescatistas();
    }

    public boolean actualizar(int id, String nombre, String rol, int experiencia) {
        return servicio.actualizarRescatista(id, nombre, rol, experiencia);
    }

    public boolean eliminar(int id) {
        return servicio.eliminarRescatista(id);
    }
}

