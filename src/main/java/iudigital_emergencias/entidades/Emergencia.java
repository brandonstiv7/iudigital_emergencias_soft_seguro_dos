package iudigital_emergencias.entidades;

public class Emergencia {

    private int id;
    private String descripcion;
    private String nivel;       // LO MANTENEMOS (tu app lo usa)
    private String ubicacion;

    // NUEVOS (opcionales)
    private Severidad severidad;
    private EstadoEmergencia estado;

    public Emergencia() {}

    public Emergencia(int id, String descripcion, String nivel, String ubicacion) {
        this.id = id;
        this.descripcion = descripcion;
        this.nivel = nivel;
        this.ubicacion = ubicacion;
        // Los nuevos campos quedan opcionales
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getNivel() { return nivel; }
    public void setNivel(String nivel) { this.nivel = nivel; }

    public String getUbicacion() { return ubicacion; }
    public void setUbicacion(String ubicacion) { this.ubicacion = ubicacion; }

    // NUEVOS GETTERS/SETTERS
    public Severidad getSeveridad() { return severidad; }
    public void setSeveridad(Severidad severidad) { this.severidad = severidad; }

    public EstadoEmergencia getEstado() { return estado; }
    public void setEstado(EstadoEmergencia estado) { this.estado = estado; }

    @Override
    public String toString() {
        return "Emergencia{" +
                "id=" + id +
                ", descripcion='" + descripcion + '\'' +
                ", nivel='" + nivel + '\'' +
                ", ubicacion='" + ubicacion + '\'' +
                ", severidad=" + severidad +
                ", estado=" + estado +
                '}';
    }
}

