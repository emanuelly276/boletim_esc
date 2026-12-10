package model;

public class Aluno {

    private String nome;
    private String matricula;
    private String turma;

    //CONSTRUTOR VAZIO

    public Aluno() {

    }

 
    //CONSTRUTOR COM PARAMETROS
    public Aluno(String nome, String matricula, String turma) {
        this.nome = nome;
        this.matricula = matricula;
        this.turma = turma;
    }

}

