package cl.gestiondefensas.model;

public enum RolExposicion {
    BACKEND("Backend"),
    FRONTEND("Frontend"),
    BASE_DATOS("Base de datos"),
    ARQUITECTURA("Arquitectura");

    private final String etiqueta;

    RolExposicion(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    public String getEtiqueta() {
        return etiqueta;
    }

    @Override
    public String toString() {
        return etiqueta;
    }
}
