package iudigital_emergencias.servicios;

import iudigital_emergencias.dao.EmergenciaDAO;
import iudigital_emergencias.entidades.Emergencia;

import java.util.List;

public class EmergenciaServicio {

    private final EmergenciaDAO dao;

    public EmergenciaServicio(EmergenciaDAO dao) {
        this.dao = dao;
    }

    // ==========================================================
    // CREAR EMERGENCIA
    // ==========================================================
    public Emergencia crearEmergencia(String descripcion, String nivel, String ubicacion) {
        Emergencia emergencia = new Emergencia(0, descripcion, nivel, ubicacion);
        return dao.guardar(emergencia);
    }

    // ==========================================================
    // LISTAR
    // ==========================================================
    public List<Emergencia> obtenerTodas() {
        return dao.obtenerTodas();
    }

    // ==========================================================
    // BUSCAR POR ID
    // ==========================================================
    public Emergencia buscarPorId(int id) {
        return dao.buscarPorId(id);
    }

    // ==========================================================
    // ACTUALIZAR EMERGENCIA
    // ==========================================================
    public void actualizarEmergencia(int id, String nuevaDesc, String nuevoNivel, String nuevaUbicacion) {

        Emergencia e = dao.buscarPorId(id);

        if (e == null) {
            System.out.println("❌ No existe una emergencia con ID: " + id);
            return;
        }

        e.setDescripcion(nuevaDesc);
        e.setNivel(nuevoNivel);
        e.setUbicacion(nuevaUbicacion);

        System.out.println("✔ Emergencia actualizada correctamente");
    }

    // ==========================================================
    // ELIMINAR
    // ==========================================================
    public boolean eliminar(int id) {
        return dao.eliminar(id);
    }
}

