public class Main {
    public static void main(String[] args) {

        Camioneta camionetaUno = new Camioneta(
                "ROJO",
                "TOYOTA",
                20.500,
                4,
                5,
                80.50,
                4
        );

        Moto moto = new Moto(
                "BLANCO",
                "TOYOTA",
                6500.30,
                2,
                2,
                20.50
        );

        Compra compra = new Compra("PEDRO GONZALEZ", camionetaUno);
        Compra compraDos = new Compra("KEVIN VILLCA", moto);
    }
}