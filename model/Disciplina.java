package model;

public class Disciplina {

    private String materia;
    private String trimestre;
    

    //CONSTRUTOR VAZIO

    public Disciplina() {

    }

    //CONSTRUTOR COM PARAMETROS
    public Disciplina(String materia, String trimestre) {
        this.materia = materia;
        this.trimestre = trimestre;
    
    }


    public String getMateria() {
        return this.materia;
    }
    
    public void setMateria(String Materia) {
        this.materia = materia;
    }

        public String getTrimestre() {
        return this.trimestre;
    }
    
    public void setTrimestre(String Trimestre) {
        this.trimestre = trimestre;
    }


}
