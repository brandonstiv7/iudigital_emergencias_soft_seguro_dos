package iudigital_emergencias.servicios;

import iudigital_emergencias.dao.ReporteDAO;
import iudigital_emergencias.entidades.Reporte;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ReporteServicioTest {

    private ReporteServicio servicio;

    @BeforeEach
    void setUp() {
        servicio = new ReporteServicio(new ReporteDAO());
    }

    @Test
    void testCrearReporte() {
        Reporte r = servicio.crearReporte("Incendio en bodega", 1, 101);

        assertNotNull(r);
        assertEquals(1, r.getId());
        assertEquals("Incendio en bodega", r.getDescripcion());
        assertEquals(1, r.getIdEmergencia());
        assertEquals(101, r.getIdRescatista());
        assertEquals(LocalDate.now(), r.getFecha());
    }

    @Test
    void testObtenerTodos() {
        servicio.crearReporte("Incendio", 1, 101);
        servicio.crearReporte("Rescate vehicular", 2, 102);

        List<Reporte> lista = servicio.obtenerTodos();

        assertEquals(2, lista.size());
    }

    @Test
    void testBuscarPorId() {
        servicio.crearReporte("Incendio", 1, 101);

        Reporte r = servicio.buscarPorId(1);

        assertNotNull(r);
        assertEquals("Incendio", r.getDescripcion());
    }

    @Test
    void testBuscarPorIdNoExistente() {
        Reporte r = servicio.buscarPorId(999);

        assertNull(r);
    }

    @Test
    void testEliminarReporte() {
        servicio.crearReporte("Incendio", 1, 101);

        boolean eliminado = servicio.eliminarReporte(1);

        assertTrue(eliminado);
        assertEquals(0, servicio.obtenerTodos().size());
    }

    @Test
    void testEliminarReporteNoExistente() {
        boolean eliminado = servicio.eliminarReporte(999);

        assertFalse(eliminado);
    }

    @Test
    void testActualizarReporte() {
        servicio.crearReporte("Incendio", 1, 101);

        Reporte r = new Reporte();
        r.setId(1);
        r.setDescripcion("Incendio actualizado");
        r.setFecha(LocalDate.now());
        r.setIdEmergencia(2);
        r.setIdRescatista(202);

        servicio.actualizar(r);

        Reporte actualizado = servicio.buscarPorId(1);

        assertNotNull(actualizado);
        assertEquals("Incendio actualizado", actualizado.getDescripcion());
        assertEquals(2, actualizado.getIdEmergencia());
        assertEquals(202, actualizado.getIdRescatista());
    }
}
