public class Transporte {
    private String marca;
    private int anio;
    private float velocidad;

    public Transporte(String marca, int anio) {
        this.marca = marca;
        this.anio = anio;
        this.velocidad = 0.0f;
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

    public String mostrarInfo() {
        return "Marca: " + marca + ", Año: " + anio + ", Velocidad: " + velocidad + " km/h";
    }

    public void acelerar() {
        velocidad += 5.0f;
        System.out.println("El transporte " + marca + " acelera a " + velocidad + " km/h");
    }
}