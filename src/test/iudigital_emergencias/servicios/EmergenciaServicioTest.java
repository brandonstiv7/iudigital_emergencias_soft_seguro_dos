package iudigital_emergencias.servicios;

import iudigital_emergencias.dao.EmergenciaDAO;
import iudigital_emergencias.entidades.Emergencia;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class EmergenciaServicioTest {

    private EmergenciaServicio servicio;

    @BeforeEach
    void setUp() {
        servicio = new EmergenciaServicio(new EmergenciaDAO());
    }

    @Test
    void testRegistrarEmergencia() {
        Emergencia e = servicio.registrarEmergencia("Incendio", "Alta", "Centro");

        assertNotNull(e);
        assertEquals(1, e.getId());
        assertEquals("Incendio", e.getDescripcion());
        assertEquals("Alta", e.getNivel());
        assertEquals("Centro", e.getUbicacion());
    }

    @Test
    void testListarEmergencias() {
        servicio.registrarEmergencia("Incendio", "Alta", "Centro");
        servicio.registrarEmergencia("Accidente", "Media", "Norte");

        List<Emergencia> lista = servicio.listarEmergencias();

        assertEquals(2, lista.size());
    }

    @Test
    void testBuscarPorId() {
        servicio.registrarEmergencia("Incendio", "Alta", "Centro");

        Emergencia encontrada = servicio.buscarPorId(1);

        assertNotNull(encontrada);
        assertEquals("Incendio", encontrada.getDescripcion());
    }

    @Test
    void testActualizarEmergencia() {
        servicio.registrarEmergencia("Incendio", "Alta", "Centro");

        boolean actualizado = servicio.actualizar(1, "Incendio forestal", "Alta", "Sur");

        assertTrue(actualizado);

        Emergencia e = servicio.buscarPorId(1);
        assertEquals("Incendio forestal", e.getDescripcion());
        assertEquals("Sur", e.getUbicacion());
    }

    @Test
    void testEliminarEmergencia() {
        servicio.registrarEmergencia("Incendio", "Alta", "Centro");

        boolean eliminado = servicio.eliminarEmergencia(1);

        assertTrue(eliminado);
        assertNull(servicio.buscarPorId(1));
    }
}
