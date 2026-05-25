import java.util.HashSet;

public class HeandsOnOO3 {
    public static void main(String[] args) {

        // Criando o HashSet
        HashSet<String> alunos = new HashSet<>();

        // Adicionando nomes (com repetições)
        alunos.add("Ana");
        alunos.add("Carlos");
        alunos.add("Mariana");
        alunos.add("Ana");
        alunos.add("João");
        alunos.add("Carlos");

        // Mostrando a lista final sem repetições
        System.out.println("Alunos presentes:");
        for (String aluno : alunos) {
            System.out.println("- " + aluno);
        }

        // Mostrando a quantidade de alunos presentes
        System.out.println("\nQuantidade de alunos presentes: " + alunos.size());
    }
}