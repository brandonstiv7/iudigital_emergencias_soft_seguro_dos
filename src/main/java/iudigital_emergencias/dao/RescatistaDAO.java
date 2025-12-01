package iudigital_emergencias.dao;

import iudigital_emergencias.entidades.Rescatista;

import java.util.ArrayList;
import java.util.List;

public class RescatistaDAO {

    private final List<Rescatista> rescatistas = new ArrayList<>();
    private int sequence = 1;

    public Rescatista guardar(Rescatista rescatista) {
        rescatista.setId(sequence++);
        rescatistas.add(rescatista);
        return rescatista;
    }

    public List<Rescatista> obtenerTodos() {
        return rescatistas;
    }

    public Rescatista buscarPorId(int id) {
        return rescatistas.stream()
                .filter(r -> r.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public boolean eliminar(int id) {
        return rescatistas.removeIf(r -> r.getId() == id);
    }
}
