public class Ciclo {
    private String marca;
    private int anio;
    private float velocidad;
    private int numeroMarchas;

    public Ciclo(String marca, int anio, int numeroMarchas) {
        this.marca = marca;
        this.anio = anio;
        this.velocidad = 0.0f;
        this.numeroMarchas = numeroMarchas;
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

    public int getNumeroMarchas() {
        return numeroMarchas;
    }

    public void setNumeroMarchas(int numeroMarchas) {
        this.numeroMarchas = numeroMarchas;
    }

    public String mostrarInfo() {
        return "Marca: " + marca + ", Año: " + anio + ", Velocidad: " + velocidad + " km/h, Número de marchas: " + numeroMarchas;
    }

    public void acelerar() {
        velocidad += 3.0f;
        System.out.println("El ciclo " + marca + " pedalea rápidamente a " + velocidad + " km/h");
    }
}