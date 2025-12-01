package iudigital_emergencias.servicios;

import iudigital_emergencias.dao.ReporteDAO;
import iudigital_emergencias.entidades.Reporte;

import java.time.LocalDate;
import java.util.List;

public class ReporteServicio {

    private ReporteDAO dao;

    // Constructor por defecto
    public ReporteServicio() {
        this.dao = new ReporteDAO();
    }

    // Constructor con inyección
    public ReporteServicio(ReporteDAO reporteDAO) {
        this.dao = reporteDAO;
    }

    // Crear un nuevo reporte
    public Reporte crearReporte(String descripcion, int idEmergencia, int idRescatista) {

        Reporte r = new Reporte();
        r.setDescripcion(descripcion);
        r.setFecha(LocalDate.now());
        r.setIdEmergencia(idEmergencia);
        r.setIdRescatista(idRescatista);

        return dao.insertReporte(r);
    }

    // Listar todos
    public List<Reporte> obtenerTodos() {
        return dao.listarReportes();
    }

    // Buscar por ID
    public Reporte buscarPorId(int id) {
        return dao.buscarPorId(id);
    }

    // Eliminar simple
    public boolean eliminar(int id) {
        return dao.eliminarReporte(id);
    }

    // Actualizar usando objeto
    public void actualizar(Reporte r) {
        dao.actualizarReporte(r);
    }

    public boolean eliminarReporte(int id) {
        return dao.eliminarReporte(id);
    }

    public List<Reporte> listarReportes() {
        return dao.listarReportes();
    }

    // Actualizar por parámetros
    public boolean actualizar(int id, String descripcion, int idEmergencia, int idRescatista) {

        Reporte r = buscarPorId(id);
        if (r == null) {
            return false;
        }

        r.setDescripcion(descripcion);
        r.setIdEmergencia(idEmergencia);
        r.setIdRescatista(idRescatista);
        r.setFecha(LocalDate.now());

        actualizar(r);
        return true;
    }
}


