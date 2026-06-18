package org.example;

public class Serie extends Contenido {
    private int temporadas;

    public Serie(int temporadas) {
        this.temporadas = temporadas;
    }

    public Serie(String titulo, String genero, double duracion, int temporadas) {
        super(titulo, genero, duracion);
        setTemporadas(temporadas);
    }

    // Setter validado
    public void setTemporadas(int temporadas) {
        if (temporadas <= 0) {
            System.out.println("El número de temporadas debe ser mayor a 0.");
            this.temporadas = 1;
        } else {
            this.temporadas = temporadas;
        }
    }

    // Getter con formato
    public String getTemporadas() {
        return "Temporadas: " + temporadas;
    }

    // Solo Serie tiene este método
    public int numeroDeEpisodios() {
        return temporadas * 10; // promedio de 10 episodios por temporada
    }

    @Override
    public String obtenerTipoContenido() {
        return "Serie";
    }

    @Override
    public double obtenerTiempoTotal() {
        return getDuracionRaw() * numeroDeEpisodios();
    }

    @Override
    public void obtenerDatosParticulares() {
        System.out.println(getTemporadas());
        System.out.println("Número de episodios: " + numeroDeEpisodios());
    }

    @Override
    public void reproducir() {
        System.out.println("Reproduciendo serie: " + getTituloRaw());
        System.out.println("Temporadas: " + temporadas);
        System.out.println("Género: " + getGeneroRaw() + " | Duración por ep.: " + getDuracionRaw() + " min");
    }

    @Override
    public String toString() {
        return "[SERIE] " + super.toString() + " | " + getTemporadas();
    }
}