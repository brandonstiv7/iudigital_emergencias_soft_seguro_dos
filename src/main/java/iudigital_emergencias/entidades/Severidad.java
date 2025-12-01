package iudigital_emergencias.entidades;

public enum Severidad {
    CRITICO(4),
    GRAVE(3),
    MODERADO(2),
    LEVE(1);

    private final int nivel;

    Severidad(int nivel) {
        this.nivel = nivel;
    }

    public int getNivel() {
        return nivel;
    }
}
