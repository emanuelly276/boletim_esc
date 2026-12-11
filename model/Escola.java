package model;

public class Escola {

    private String escola;
    private String diretor;
    private String pedagoga;


    //CONSTRUTOR VAZIO

    public Escola() {

    }

    //CONSTRUTOR COM PARAMETROS
    public Escola(String escola, String diretor, String pedagoga) {
        this.escola = escola;
        this.diretor = diretor;
        this.pedagoga = pedagoga;
    }

    public String getEscola() {
        return this.escola;
    }
    
    public void setEscola(String Escola) {
        this.escola = escola;
    }

        public String getDiretor() {
        return this.diretor;
    }
    
    public void setDiretor(String Diretor) {
        this.diretor = diretor;
    }

        public String getPedagoga() {
        return this.pedagoga;
    }
    
    public void setPedagoga(String Pedagoga) {
        this.pedagoga = pedagoga;
    }

}
