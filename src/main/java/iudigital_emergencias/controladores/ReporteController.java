package iudigital_emergencias.controladores;

import iudigital_emergencias.entidades.Reporte;
import iudigital_emergencias.servicios.ReporteServicio;

import java.util.List;

public class ReporteController {

    private final ReporteServicio servicio;

    public ReporteController(ReporteServicio servicio) {
        this.servicio = servicio;
    }

    public Reporte crear(String descripcion, int idEmergencia, int idRescatista) {
        return servicio.crearReporte(descripcion, idEmergencia, idRescatista);
    }

    public List<Reporte> listar() {
        return servicio.obtenerTodos();
    }

    public boolean eliminar(int id) {
        return servicio.eliminarReporte(id);
    }

    // ACTUALIZAR REPORTE (CORRECTO)
    public boolean actualizar(int id, String descripcion, int idEmergencia, int idRescatista) {

        Reporte r = servicio.buscarPorId(id);
        if (r == null) {
            return false;
        }

        r.setDescripcion(descripcion);
        r.setIdEmergencia(idEmergencia);
        r.setIdRescatista(idRescatista);
        r.setFecha(java.time.LocalDate.now());

        servicio.actualizar(r);

        return true;
    }
}


