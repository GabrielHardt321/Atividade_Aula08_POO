package At_3;

class Pessoa {
    String nome;

    public Pessoa(String nome) {
        this.nome = nome;
    }
}

class Aluno extends Pessoa {
    String matricula;

    public Aluno(String nome, String matricula) {
        super(nome);
        this.matricula = matricula;
    }
}