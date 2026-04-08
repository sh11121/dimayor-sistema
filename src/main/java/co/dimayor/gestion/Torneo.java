package co.dimayor.gestion;

import co.dimayor.modelo.Equipo;
import java.util.ArrayList;
import java.util.List;

public class Torneo {
    private final String nombre;
    private final List<Equipo> equipos;

    public Torneo(String nombre) {
        this.nombre  = nombre;
        this.equipos = new ArrayList<>();
    }

    public void agregarEquipo(Equipo e) {
        equipos.add(e);
    }

    public void agregarEquipo(String nombre, String ciudad, int pg, int pe, int pp) {
        equipos.add(new Equipo(nombre, ciudad, pg, pe, pp));
    }

    public void listarEquipos() {
        System.out.println("\n══════════════════════════════════════════════════════════════");
        System.out.println("  TABLA DE POSICIONES - " + nombre);
        System.out.println("══════════════════════════════════════════════════════════════");
        System.out.printf("%-28s | %-4s %-4s %-4s %-4s %-6s%n",
                "EQUIPO", "PG", "PE", "PP", "PJ", "PTS");
        System.out.println("──────────────────────────────────────────────────────────────");
        for (Equipo e : equipos) {
            System.out.println(e.mostrarInfo());
        }
        System.out.println("══════════════════════════════════════════════════════════════");
    }

    public int obtenerMayorPuntaje() {
        int max = 0;
        for (Equipo e : equipos) {
            if (e.getPuntos() > max) max = e.getPuntos();
        }
        return max;
    }

    public List<Equipo> equiposConMayorPuntaje() {
        int max = obtenerMayorPuntaje();
        List<Equipo> lideres = new ArrayList<>();
        for (Equipo e : equipos) {
            if (e.getPuntos() == max) lideres.add(e);
        }
        return lideres;
    }

    public Equipo buscarEquipo(String nombre) {
        for (Equipo e : equipos) {
            if (e.getNombre().equalsIgnoreCase(nombre)) return e;
        }
        return null;
    }

    public Equipo buscarEquipo(String nombre, boolean flexible) {
        String clave = flexible ? normalizar(nombre) : nombre.toLowerCase();
        for (Equipo e : equipos) {
            String candidato = flexible ? normalizar(e.getNombre()) : e.getNombre().toLowerCase();
            if (candidato.equals(clave)) return e;
        }
        return null;
    }

    private String normalizar(String s) {
        return s.toLowerCase()
                .replace("á","a").replace("é","e")
                .replace("í","i").replace("ó","o")
                .replace("ú","u").replace(" ","");
    }

    public List<Equipo> getEquipos() { return equipos; }
    public String getNombre()        { return nombre; }
}