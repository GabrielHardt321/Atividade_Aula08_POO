package At_2;

class Forma {
    String cor;
    boolean preenchida;
}

class Retangulo extends Forma {
    double largura;
    double altura;

    public double calcularArea() {
        return largura * altura;
    }
}

class Circulo extends Forma {
    double raio;

    public double calcularArea() {
        return Math.PI * raio * raio;
    }
}
