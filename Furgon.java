public class Furgon {
    private String marca;
    private int anio;
    private float velocidad;
    private float capacidadCarga;

    public Furgon(String marca, int anio, float capacidadCarga) {
        this.marca = marca;
        this.anio = anio;
        this.velocidad = 0.0f;
        this.capacidadCarga = capacidadCarga;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public float getVelocidad() {
        return velocidad;
    }

    public void setVelocidad(float velocidad) {
        this.velocidad = velocidad;
    }

    public float getCapacidadCarga() {
        return capacidadCarga;
    }

    public void setCapacidadCarga(float capacidadCarga) {
        this.capacidadCarga = capacidadCarga;
    }

    public String mostrarInfo() {
        return "Marca: " + marca + ", Año: " + anio + ", Velocidad: " + velocidad + " km/h, Capacidad de carga: " + capacidadCarga + " toneladas";
    }

    public void acelerar() {
        velocidad += 10.0f;
        System.out.println("El furgón " + marca + " acelera pesadamente a " + velocidad + " km/h");
    }
}