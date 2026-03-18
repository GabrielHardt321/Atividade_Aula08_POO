package At_1;

public class Main {
    public static void main(String[] args) {

        Gerente g = new Gerente();

        g.nome = "Beto";
        g.salario = 1870;
        g.setor = "Auxiliar de TI";

        System.out.println("\nNome: " + g.nome);
        System.out.println("Salário: " + g.salario);
        System.out.println("Setor: " + g.setor);
    }
}
