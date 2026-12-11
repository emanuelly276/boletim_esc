import model.Aluno;
import model.Escola;
import model.Disciplina;
import model.Turma;
import model.Nota;

public class Boletim {
    public static void main(String[] args) {
    
    Scanner sc = new Scanner(System.in);

    System.out.println("-----Cadastro do aluno-----");

    System.out.println("Qual o nome do aluno?");
    String nome = sc.nextLine();

    System.out.println("Qual o numero do matricula do aluno?");
    String matricula = sc.nextLine();

    Aluno aluno = new Aluno(nome, matricula);

    System.out.println("Nome:" + aluno.getNome());
    System.out.println("Matricula:" + matricula.getMatricula());

    }

}
    
