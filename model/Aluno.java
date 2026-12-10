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

    //GETTERS E SETTERS

    public String getNome() {
        return this.nome;
    }
    
    public void setNome(String Nome) {
        this.nome = nome;
    }


    public String getMatricula() {
        return this.matricula;
    }
    
    public void setMatricula(String Matricula) {
        this.matricula = matricula;
    }

    public String getTurma() {
        return this.turma;
    }
    
    public void setTurma(String Turma) {
        this.turma = turma;
    }

}

