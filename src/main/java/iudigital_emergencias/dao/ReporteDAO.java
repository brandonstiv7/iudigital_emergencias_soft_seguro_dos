package iudigital_emergencias.dao;

import iudigital_emergencias.entidades.Reporte;
import java.util.ArrayList;
import java.util.List;

public class ReporteDAO {

    private final List<Reporte> reportes = new ArrayList<>();
    private int sequence = 1;

    // ==========================================================
    // INSERTAR REPORTE (equivalente a insertReporte)
    // ==========================================================
    public Reporte insertReporte(Reporte r) {
        r.setId(sequence++);     // Generar ID automático
        reportes.add(r);
        System.out.println("Reporte registrado correctamente.");
        return r;
    }

    // ==========================================================
    // LISTAR REPORTES (equivalente a listarReportes)
    // ==========================================================
    public List<Reporte> listarReportes() {
        return new ArrayList<>(reportes); // Se retorna una copia para evitar modificaciones externas
    }

    // ==========================================================
    // BUSCAR POR ID (para actualizaciones y eliminaciones)
    // ==========================================================
    public Reporte buscarPorId(int id) {
        return reportes.stream()
                .filter(r -> r.getId() == id)
                .findFirst()
                .orElse(null);
    }

    // ==========================================================
    // ACTUALIZAR REPORTE
    // ==========================================================
    public void actualizarReporte(Reporte r) {

        Reporte existente = buscarPorId(r.getId());
        if (existente == null) {
            System.out.println("❌ No existe un reporte con ese ID.");
            return;
        }

        existente.setDescripcion(r.getDescripcion());
        existente.setFecha(r.getFecha());
        existente.setIdEmergencia(r.getIdEmergencia());
        existente.setIdRescatista(r.getIdRescatista());

        System.out.println("Reporte actualizado exitosamente.");
    }

    // ==========================================================
    // ELIMINAR REPORTE
    // ==========================================================
    public boolean eliminarReporte(int id) {
        boolean eliminado = reportes.removeIf(r -> r.getId() == id);

        if (eliminado) {
            System.out.println("Reporte eliminado.");
        } else {
            System.out.println("❌ No existe un reporte con ese ID.");
        }
        return eliminado;
    }
}


