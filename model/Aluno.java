package model;

public class Aluno {

    private String nome;
    private String matricula;


    //CONSTRUTOR VAZIO

    public Aluno() {

    }

 
    //CONSTRUTOR COM PARAMETROS
    public Aluno(String nome, String matricula) {
        this.nome = nome;
        this.matricula = matricula;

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

}

