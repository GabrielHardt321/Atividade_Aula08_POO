package At_2;

public class Main {
    public static void main(String[] args) {

        Retangulo r = new Retangulo();
        r.largura = 5;
        r.altura = 10;

        Circulo c = new Circulo();
        c.raio = 3;

        System.out.println("\nÁrea do Retângulo: " + r.calcularArea());
        System.out.println("Área do Círculo: " + c.calcularArea());
    }
}