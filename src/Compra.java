public class Compra {

    // Atributos
    private String cliente;
    private Moto moto;
    private Camioneta camioneta;

    // Constructor que se encargue para la compra con solo camioneta
    public Compra(
            String cliente,
            Camioneta camioneta) {
        this.cliente = cliente;
        this.camioneta = camioneta;
    }

    // Constructor que se encargue para la compra con solo moto
    public Compra(
            String cliente,
            Moto moto) {
        this.cliente = cliente;
        this.moto = moto;
    }

    public String getCliente() {
        return cliente;
    }

    public Camioneta getCamioneta() {
        return camioneta;
    }
}