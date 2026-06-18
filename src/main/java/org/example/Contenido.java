package org.example;

public abstract class Contenido {
    private String titulo;
    private String genero;
    private double duracion;

    public Contenido() {}

    public Contenido(String titulo, String genero, double duracion) {
        setTitulo(titulo);
        setGenero(genero);
        setDuracion(duracion);
    }

    // Setters validados
    public void setTitulo(String titulo) {
        if (titulo != null && !titulo.trim().isEmpty()) {
            this.titulo = titulo;
        } else {
            this.titulo = "Sin titulo";
        }
    }

    public void setGenero(String genero) {
        if (genero != null && !genero.trim().isEmpty()) {
            this.genero = genero;
        } else {
            this.genero = "Sin género";
        }
    }

    public void setDuracion(double duracion) {
        if (duracion > 0) {
            this.duracion = duracion;
        } else {
            this.duracion = 1;
        }
    }

    // Getters con formato
    public String getTitulo()   { return "Titulo: " + titulo; }
    public String getGenero()   { return "Género: " + genero; }
    public String getDuracion() { return String.format("Duración: %.2f minutos", duracion); }

    // Getters raw para uso interno
    protected String getTituloRaw()    { return titulo; }
    protected String getGeneroRaw()    { return genero; }
    protected double getDuracionRaw()  { return duracion; }

    // No abstracto - igual para todos (datos de la clase padre)
    public void obtenerDatosGenerales() {
        System.out.println(getTitulo());
        System.out.println(getGenero());
        System.out.println(getDuracion());
    }

    // Abstractos - cada clase los implementa diferente
    public abstract void reproducir();
    public abstract String obtenerTipoContenido();
    public abstract double obtenerTiempoTotal();
    public abstract void obtenerDatosParticulares();

    @Override
    public String toString() {
        return getTitulo() + "|" + getGenero() + "| " + getDuracion();
    }
}