package model;

public class Nota {

    private String nota;
    private String notaFinal;
    
    //CONSTRUTOR VAZIO

    public Nota() {

    }

    //CONSTRUTOR COM PARAMETROS
    public Nota(String nota, String notaFinal) {
        this.nota = nota;
        this.notaFinal = notaFinal;
    
    }

    public String getNota() {
        return this.nota;
    }
    
    public void setNota(String Materia) {
        this.nota = nota;
    }

    public String getNotaFinal() {
        return this.notaFinal;
    }
    
    public void setNotaFinal(String Materia) {
        this.notaFinal = notaFinal;
    }

}
