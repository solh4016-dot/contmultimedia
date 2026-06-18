package org.example;

public class Podcast extends Contenido {
    private String nombrePresentador;

    public Podcast(String nombrePresentador) {
        this.nombrePresentador = nombrePresentador;
    }

    public Podcast(String titulo, String genero, double duracion, String nombrePresentador) {
        super(titulo, genero, duracion);
        setNombrePresentador(nombrePresentador);
    }

    // Setter validado
    public void setNombrePresentador(String nombrePresentador) {
        if (nombrePresentador == null || nombrePresentador.trim().isEmpty()) {
            System.out.println("El nombre del presentador no puede estar vacío.");
            this.nombrePresentador = "Desconocido";
        } else {
            this.nombrePresentador = nombrePresentador.trim();
        }
    }

    // Getter con formato
    public String getNombrePresentador() {
        return "Presentador: " + nombrePresentador;
    }

    @Override
    public String obtenerTipoContenido() {
        return "Podcast";
    }

    @Override
    public double obtenerTiempoTotal() {
        return getDuracionRaw();
    }

    @Override
    public void obtenerDatosParticulares() {
        System.out.println(getNombrePresentador());
    }

    @Override
    public void reproducir() {
        System.out.println("Reproduciendo: " + getTituloRaw());
        System.out.println("Presentador: " + nombrePresentador);
        System.out.println("Género: " + getGeneroRaw() + " | Duración: " + getDuracionRaw() + " min");
    }

    @Override
    public String toString() {
        return "[PODCAST] " + super.toString() + " | " + getNombrePresentador();
    }
}