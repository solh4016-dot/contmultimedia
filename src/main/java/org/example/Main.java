package org.example;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static ArrayList<Contenido> lista = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion = 0;

        while (opcion != 9) {
            System.out.println("1. Registrar película");
            System.out.println("2. Registrar serie");
            System.out.println("3. Registrar podcast");
            System.out.println("4. Mostrar por tipo (película/serie/podcast)");
            System.out.println("5. Mostrar tiempo total de cada contenido");
            System.out.println("6. Mostrar número de episodios de series");
            System.out.println("7. Mostrar datos generales");
            System.out.println("8. Mostrar datos particulares");
            System.out.println("9. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            if (opcion == 1) {
                System.out.print("Titulo: ");
                String titulo = sc.nextLine();
                System.out.print("Género: ");
                String genero = sc.nextLine();
                System.out.print("Duración: ");
                double duracion = sc.nextDouble();
                sc.nextLine();
                System.out.print("Director: ");
                String director = sc.nextLine();
                lista.add(new Pelicula(titulo, genero, duracion, director));

            } else if (opcion == 2) {
                System.out.print("Titulo: ");
                String titulo = sc.nextLine();
                System.out.print("Género: ");
                String genero = sc.nextLine();
                System.out.print("Duración: ");
                double duracion = sc.nextDouble();
                sc.nextLine();
                System.out.print("Temporadas: ");
                int temporadas = sc.nextInt();
                sc.nextLine();
                lista.add(new Serie(titulo, genero, duracion, temporadas));

            } else if (opcion == 3) {
                System.out.print("Titulo: ");
                String titulo = sc.nextLine();
                System.out.print("Género: ");
                String genero = sc.nextLine();
                System.out.print("Duración: ");
                double duracion = sc.nextDouble();
                sc.nextLine();
                System.out.print("Presentador: ");
                String presentador = sc.nextLine();
                lista.add(new Podcast(titulo, genero, duracion, presentador));

            } else if (opcion == 4) {
                System.out.print("¿Qué tipo mostrar? (película/serie/podcast): ");
                String tipo = sc.nextLine();
                for (Contenido c : lista) {
                    if (c.obtenerTipoContenido().equalsIgnoreCase(tipo)) {
                        System.out.println(c);
                    }
                }

            } else if (opcion == 5) {
                for (Contenido c : lista) {
                    System.out.println(c.getTituloRaw() + " - Tiempo total: " + c.obtenerTiempoTotal() + " min");
                }

            } else if (opcion == 6) {
                for (Contenido c : lista) {
                    if (c instanceof Serie) {
                        Serie s = (Serie) c;
                        System.out.println(s.getTituloRaw() + " - Episodios totales: " + s.numeroDeEpisodios());
                    }
                }

            } else if (opcion == 7) {
                for (Contenido c : lista) {
                    System.out.println("\n-- " + c.obtenerTipoContenido() + " --");
                    c.obtenerDatosGenerales();
                }

            } else if (opcion == 8) {
                for (Contenido c : lista) {
                    System.out.println("\n-- " + c.obtenerTipoContenido() + " --");
                    c.obtenerDatosParticulares();
                }
            }
        }
    }
}