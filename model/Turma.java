package model;

public class Turma {

    private String sala;
    private String turno;

    //CONSTRUTOR VAZIO

    public Turma() {

    }

    //CONSTRUTOR COM PARAMETROS
    public Turma(String sala, String turno) {
        this.sala = sala;
        this.turno = turno;
    
    }

    public String getSala() {
        return this.sala;
    }
    
    public void setSala(String Sala) {
        this.sala = sala;
    }

        public String getTurno() {
        return this.turno;
    }
    
    public void setTurno(String Turno) {
        this.turno = turno;
    }


}    
