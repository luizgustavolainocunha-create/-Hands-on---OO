import java.util.ArrayList;

public class HeandsOnOO2{
    public static void main(String[] args) {

        // Criando a lista de notas
        ArrayList<Double> notas = new ArrayList<>();

        // Adicionando 4 notas
        notas.add(8.5);
        notas.add(7.0);
        notas.add(6.5);
        notas.add(9.0);

        // Calculando a média
        double soma = 0;

        for (Double nota : notas) {
            soma += nota;
        }

        double media = soma / notas.size();

        // Mostrando a média
        System.out.println("Média da turma: " + media);

        // Verificando se a média é maior ou igual a 7
        if (media >= 7) {
            System.out.println("A turma ficou com média maior ou igual a 7.");
        } else {
            System.out.println("A turma ficou com média menor que 7.");
        }
    }
}