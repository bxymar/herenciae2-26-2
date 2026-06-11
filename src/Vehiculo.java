public class Vehiculo {

    // Atributos
    private String color;
    private String marca;
    private double precio;
    private int numeroRuedas;
    private int capacidad;
    private double tamanioMotor;

    // Constructor
    public Vehiculo(String color,
                    String marca,
                    double precio,
                    int numeroRuedas,
                    int capacidad,
                    double tamanioMotor) {
        this.color = color;
        this.marca = marca;
        this.precio = precio;
        this.numeroRuedas = numeroRuedas;
        this.capacidad = capacidad;
        this.tamanioMotor = tamanioMotor;
    }

    public String getColor() {
        return color;
    }

    public String getMarca() {
        return marca;
    }

    public double getPrecio() {
        return precio;
    }

    public int getNumeroRuedas() {
        return numeroRuedas;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public double getTamanioMotor() {
        return tamanioMotor;
    }
}