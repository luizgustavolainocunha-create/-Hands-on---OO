import java.util.LinkedList;
import java.util.Queue;

public class HeandsOnOO5 {
    public static void main(String[] args) {

        // Criando a fila
        Queue<String> fila = new LinkedList<>();

        // Adicionando 5 clientes
        fila.add("Carlos");
        fila.add("Ana");
        fila.add("João");
        fila.add("Marina");
        fila.add("Pedro");

        // Mostrando o próximo cliente
        System.out.println("Próximo cliente a ser atendido: " + fila.peek());

        // Atendendo 2 clientes
        System.out.println("Cliente atendido: " + fila.poll());
        System.out.println("Cliente atendido: " + fila.poll());

        // Mostrando a fila atualizada
        System.out.println("Fila atualizada: " + fila);
    }
}