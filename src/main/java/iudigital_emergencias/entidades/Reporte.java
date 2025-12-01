package iudigital_emergencias.entidades;

import java.time.LocalDate;

public class Reporte {

    private int id;
    private String descripcion;
    private LocalDate fecha;
    private int idEmergencia;
    private int idRescatista;

    public Reporte() {}

    public Reporte(int id, String descripcion, LocalDate fecha,
                   int idEmergencia, int idRescatista) {
        this.id = id;
        this.descripcion = descripcion;
        this.fecha = fecha;
        this.idEmergencia = idEmergencia;
        this.idRescatista = idRescatista;
    }

    // ---------- GETTERS ----------
    public int getId() {
        return id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public int getIdEmergencia() {
        return idEmergencia;
    }

    public int getIdRescatista() {
        return idRescatista;
    }

    // ---------- SETTERS ----------
    public void setId(int id) {
        this.id = id;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public void setIdEmergencia(int idEmergencia) {
        this.idEmergencia = idEmergencia;
    }

    public void setIdRescatista(int idRescatista) {
        this.idRescatista = idRescatista;
    }

    @Override
    public String toString() {
        return "Reporte{" +
                "id=" + id +
                ", descripcion='" + descripcion + '\'' +
                ", fecha=" + fecha +
                ", idEmergencia=" + idEmergencia +
                ", idRescatista=" + idRescatista +
                '}';
    }
}
