package org.example;

public class Pelicula extends Contenido {
    private String director;

    public Pelicula(String titulo, String genero, double duracion, String director) {
        super(titulo, genero, duracion);
        setDirector(director);
    }

    // Setter validado
    public void setDirector(String director) {
        if (director == null || director.trim().isEmpty()) {
            System.out.println("El director no puede estar vacío.");
            this.director = "Sin director";
        } else {
            this.director = director.trim();
        }
    }

    // Getter con formato
    public String getDirector() {
        return "Director: " + director;
    }

    @Override
    public String obtenerTipoContenido() {
        return "Película";
    }

    @Override
    public double obtenerTiempoTotal() {
        return getDuracionRaw();
    }

    @Override
    public void obtenerDatosParticulares() {
        System.out.println(getDirector());
    }

    @Override
    public void reproducir() {
        System.out.println("Reproduciendo pelicula: " + getTituloRaw());
        System.out.println("Director: " + director);
        System.out.println("Género: " + getGeneroRaw() + " | Duración: " + getDuracionRaw() + " min");
    }

    @Override
    public String toString() {
        return "[PELÍCULA] " + super.toString() + " | " + getDirector();
    }
}