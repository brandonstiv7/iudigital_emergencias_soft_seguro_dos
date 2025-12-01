package iudigital_emergencias.entidades;

public class Rescatista {

    private int id;
    private String nombre;
    private String rol;
    private int experiencia;

    public Rescatista() {}

    public Rescatista(int id, String nombre, String rol, int experiencia) {
        this.id = id;
        this.nombre = nombre;
        this.rol = rol;
        this.experiencia = experiencia;
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getRol() { return rol; }
    public void setRol(String rol) { this.rol = rol; }

    public int getExperiencia() { return experiencia; }
    public void setExperiencia(int experiencia) { this.experiencia = experiencia; }

    @Override
    public String toString() {
        return "Rescatista{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", rol='" + rol + '\'' +
                ", experiencia=" + experiencia +
                '}';
    }
}
