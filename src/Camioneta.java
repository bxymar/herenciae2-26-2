public class Camioneta extends Vehiculo{

    // Atributos
    private int cantidadPuertas;

    // Constructor
    public Camioneta(
            String color,
            String marca,
            double precio,
            int numeroRuedas,
            int capacidad,
            double tamanioMotor,
            int cantidadPuertas){
        super(
                color,
                marca,
                precio,
                numeroRuedas,
                capacidad,
                tamanioMotor);

        this.cantidadPuertas = cantidadPuertas;
    }
}