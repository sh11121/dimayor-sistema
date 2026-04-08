package co.dimayor.modelo;

public class EntidadDeportiva {
    protected String nombre;
    protected String ciudad;

    public EntidadDeportiva(String nombre, String ciudad) {
        this.nombre = nombre;
        this.ciudad = ciudad;
    }

    public String mostrarInfo() {
        return "Entidad: " + nombre + " | Ciudad: " + ciudad;
    }

    public String mostrarInfo(boolean detallado) {
        if (detallado) {
            return "=== ENTIDAD DEPORTIVA ===\nNombre : " + nombre + "\nCiudad : " + ciudad;
        }
        return mostrarInfo();
    }

    public String getNombre() { return nombre; }
    public String getCiudad() { return ciudad; }
}