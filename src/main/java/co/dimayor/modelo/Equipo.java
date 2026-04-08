package co.dimayor.modelo;

public class Equipo extends EntidadDeportiva {
    private int partidosGanados;
    private int partidosEmpatados;
    private int partidosPerdidos;

    public Equipo(String nombre, String ciudad, int pg, int pe, int pp) {
        super(nombre, ciudad);
        this.partidosGanados   = pg;
        this.partidosEmpatados = pe;
        this.partidosPerdidos  = pp;
    }

    public Equipo(String nombre, String ciudad) {
        this(nombre, ciudad, 0, 0, 0);
    }

    public int getPartidosGanados()   { return partidosGanados; }
    public int getPartidosEmpatados() { return partidosEmpatados; }
    public int getPartidosPerdidos()  { return partidosPerdidos; }

    public int getPartidosJugados() {
        return partidosGanados + partidosEmpatados + partidosPerdidos;
    }

    public int getPuntos() {
        return (partidosGanados * 3) + (partidosEmpatados * 1);
    }

    public void setPartidosGanados(int pg)   { this.partidosGanados   = pg; }
    public void setPartidosEmpatados(int pe) { this.partidosEmpatados = pe; }
    public void setPartidosPerdidos(int pp)  { this.partidosPerdidos  = pp; }

    @Override
    public String mostrarInfo() {
        return String.format("%-28s | PG:%2d  PE:%2d  PP:%2d  PJ:%2d  PTS:%3d",
                nombre, partidosGanados, partidosEmpatados,
                partidosPerdidos, getPartidosJugados(), getPuntos());
    }

    @Override
    public String mostrarInfo(boolean detallado) {
        if (detallado) {
            return String.format(
                "Equipo  : %s\nCiudad  : %s\nPG: %d  PE: %d  PP: %d  PJ: %d  PTS: %d",
                nombre, ciudad, partidosGanados, partidosEmpatados,
                partidosPerdidos, getPartidosJugados(), getPuntos());
        }
        return mostrarInfo();
    }

    public String mostrarInfo(String etiqueta) {
        return "[" + etiqueta + "] " + mostrarInfo();
    }
}