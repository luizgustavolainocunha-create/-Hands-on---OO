import java.util.HashMap;
import java.util.Map;

public class HeandsOnOO4 {
    public static void main(String[] args) {

        // Criando o HashMap
        HashMap<Integer, String> alunos = new HashMap<>();

        // Cadastrando matrícula e nome
        alunos.put(101, "Ana");
        alunos.put(102, "Carlos");
        alunos.put(103, "Mariana");
        alunos.put(104, "João");

        // Buscando um aluno pela matrícula
        int matriculaBusca = 102;

        if (alunos.containsKey(matriculaBusca)) {
            System.out.println("Aluno encontrado: " + alunos.get(matriculaBusca));
        } else {
            System.out.println("Matrícula não encontrada.");
        }

        // Removendo um aluno pela matrícula
        int matriculaRemover = 103;
        alunos.remove(matriculaRemover);

        System.out.println("\nAluno da matrícula " + matriculaRemover + " removido.");

        // Mostrando todos os alunos cadastrados
        System.out.println("\nLista de alunos cadastrados:");

        for (Map.Entry<Integer, String> aluno : alunos.entrySet()) {
            System.out.println("Matrícula: " + aluno.getKey() +
                               " | Nome: " + aluno.getValue());
        }
    }
}