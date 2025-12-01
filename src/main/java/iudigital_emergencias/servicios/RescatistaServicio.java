package iudigital_emergencias.servicios;

import iudigital_emergencias.dao.RescatistaDAO;
import iudigital_emergencias.entidades.Rescatista;

import java.util.List;

public class RescatistaServicio {

    private final RescatistaDAO dao;

    public RescatistaServicio(RescatistaDAO dao) {
        this.dao = dao;
    }

    // Crear
    public Rescatista registrarRescatista(String nombre, String rol, int experiencia) {
        Rescatista rescatista = new Rescatista(0, nombre, rol, experiencia);
        return dao.guardar(rescatista);
    }

    // Listar
    public List<Rescatista> listarRescatistas() {
        return dao.obtenerTodos();
    }

    // Buscar por ID
    public Rescatista buscarPorId(int id) {
        return dao.buscarPorId(id);
    }

    // Actualizar
    public boolean actualizarRescatista(int id, String nombre, String rol, int experiencia) {
        Rescatista r = dao.buscarPorId(id);
        if (r == null) {
            return false;
        }

        r.setNombre(nombre);
        r.setRol(rol);
        r.setExperiencia(experiencia);

        return true;
    }

    // Eliminar
    public boolean eliminarRescatista(int id) {
        return dao.eliminar(id);
    }
}

