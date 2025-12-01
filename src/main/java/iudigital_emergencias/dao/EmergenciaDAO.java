package iudigital_emergencias.dao;

import iudigital_emergencias.entidades.Emergencia;
import java.util.ArrayList;
import java.util.List;

public class EmergenciaDAO {

    private final List<Emergencia> emergencias = new ArrayList<>();
    private int sequence = 1;

    // -----------------------------
    // MÉTODO ORIGINAL (NO SE TOCA)
    // -----------------------------
    public Emergencia guardar(Emergencia emergencia) {
        emergencia.setId(sequence++);
        emergencias.add(emergencia);
        return emergencia;
    }

    // -----------------------------
    // MÉTODO ORIGINAL (NO SE TOCA)
    // -----------------------------
    public List<Emergencia> obtenerTodas() {
        return new ArrayList<>(emergencias);
    }

    // -----------------------------
    // MÉTODO ORIGINAL (NO SE TOCA)
    // -----------------------------
    public Emergencia buscarPorId(int id) {
        return emergencias.stream()
                .filter(e -> e.getId() == id)
                .findFirst()
                .orElse(null);
    }

    // -----------------------------
    // MÉTODO ORIGINAL (NO SE TOCA)
    // -----------------------------
    public boolean eliminar(int id) {
        return emergencias.removeIf(e -> e.getId() == id);
    }

    // ==========================================================
    // NUEVO — ACTUALIZAR EMERGENCIA
    // ==========================================================
    public void actualizar(Emergencia e) {
        Emergencia encontrada = buscarPorId(e.getId());
        if (encontrada == null) {
            System.out.println("❌ No existe una emergencia con ese ID.");
            return;
        }

        encontrada.setDescripcion(e.getDescripcion());
        encontrada.setNivel(e.getNivel());
        encontrada.setUbicacion(e.getUbicacion());

        // SOLO se actualizan si existen en tu clase
        try { encontrada.setEstado(e.getEstado()); } catch (Exception ignored) {}
        try { encontrada.setSeveridad(e.getSeveridad()); } catch (Exception ignored) {}

        System.out.println("Emergencia actualizada exitosamente.");
    }
}

