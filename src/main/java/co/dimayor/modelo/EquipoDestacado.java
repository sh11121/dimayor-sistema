package co.dimayor.modelo;

public class EquipoDestacado extends Equipo {
    private final int maxPuntajeHistorico;

    public EquipoDestacado(String nombre, String ciudad,
                           int pg, int pe, int pp,
                           int maxPuntajeHistorico) {
        super(nombre, ciudad, pg, pe, pp);
        this.maxPuntajeHistorico = maxPuntajeHistorico;
    }

    public int getMaxPuntajeHistorico() { return maxPuntajeHistorico; }

    @Override
    public String mostrarInfo() {
        return super.mostrarInfo() +
               String.format("  [Histórico: %d pts]", maxPuntajeHistorico);
    }
}