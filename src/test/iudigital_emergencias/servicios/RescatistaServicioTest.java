package iudigital_emergencias.servicios;

import iudigital_emergencias.dao.RescatistaDAO;
import iudigital_emergencias.entidades.Rescatista;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class RescatistaServicioTest {

    private RescatistaServicio servicio;

    @BeforeEach
    void setUp() {
        servicio = new RescatistaServicio(new RescatistaDAO());
    }

    @Test
    void testRegistrarRescatista() {
        Rescatista r = servicio.registrarRescatista("Carlos", "Bombero", 5);

        assertNotNull(r);
        assertEquals(1, r.getId());
        assertEquals("Carlos", r.getNombre());
        assertEquals("Bombero", r.getRol());
        assertEquals(5, r.getExperiencia());
    }

    @Test
    void testListarRescatistas() {
        servicio.registrarRescatista("Carlos", "Bombero", 5);
        servicio.registrarRescatista("Ana", "Paramédica", 3);

        List<Rescatista> lista = servicio.listarRescatistas();

        assertEquals(2, lista.size());
    }

    @Test
    void testEliminarRescatista() {
        servicio.registrarRescatista("Carlos", "Bombero", 5);

        boolean eliminado = servicio.eliminarRescatista(1);

        assertTrue(eliminado);
        assertEquals(0, servicio.listarRescatistas().size());
    }

    @Test
    void testEliminarRescatistaNoExistente() {
        boolean eliminado = servicio.eliminarRescatista(999);

        assertFalse(eliminado);
    }
}
