import java.util.ArrayList;
import java.util.Scanner;

class HeandsOnOO6 {
    int codigo;
    String titulo;
    String autor;
    boolean disponivel;

    // Construtor
    public HeandsOnOO6(int codigo, String titulo, String autor) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.autor = autor;
        this.disponivel = true;
    }

    // Exibir informações do livro
    public void exibir() {
        System.out.println("Código: " + codigo);
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Disponível: " + (disponivel ? "Sim" : "Não"));
        System.out.println("---------------------------");
    }
}

@SuppressWarnings("unused")
class SistemaBiblioteca {
    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {
            ArrayList<HeandsOnOO6> livros = new ArrayList<>();
            
            int opcao;
            
            do {
                System.out.println("\n===== MENU =====");
                System.out.println("1 - Cadastrar livro");
                System.out.println("2 - Listar livros");
                System.out.println("3 - Emprestar livro");
                System.out.println("4 - Devolver livro");
                System.out.println("0 - Sair");
                System.out.print("Escolha: ");
                
                opcao = sc.nextInt();
                sc.nextLine(); // limpar buffer
                
                Runnable acao = switch (opcao) {
                    case 1 -> () -> {
                        System.out.print("Código: ");
                        int codigo = sc.nextInt();
                        sc.nextLine();
                        
                        System.out.print("Título: ");
                        String titulo = sc.nextLine();
                        
                        System.out.print("Autor: ");
                        String autor = sc.nextLine();
                        
                        livros.add(new HeandsOnOO6(codigo, titulo, autor));
                        System.out.println("Livro cadastrado com sucesso!");
                    };
                    case 2 -> () -> {
                        if (livros.isEmpty()) {
                            System.out.println("Nenhum livro cadastrado.");
                        } else {
                            System.out.println("\n=== LISTA DE LIVROS ===");
                            for (HeandsOnOO6 livro : livros) {
                                livro.exibir();
                            }
                        }
                    };
                    case 3 -> () -> {
                        System.out.print("Digite o código do livro: ");
                        int codEmprestimo = sc.nextInt();
                        
                        boolean encontradoEmprestimo = false;
                        
                        for (HeandsOnOO6 livro : livros) {
                            if (livro.codigo == codEmprestimo) {
                                encontradoEmprestimo = true;
                                
                                if (livro.disponivel) {
                                    livro.disponivel = false;
                                    System.out.println("Livro emprestado com sucesso!");
                                } else {
                                    System.out.println("Livro indisponível.");
                                }
                            }
                        }
                        
                        if (!encontradoEmprestimo) {
                            System.out.println("Livro não encontrado.");
                        }
                    };
                    case 4 -> () -> {
                        System.out.print("Digite o código do livro: ");
                        int codDevolucao = sc.nextInt();
                        
                        boolean encontradoDevolucao = false;
                        
                        for (HeandsOnOO6 livro : livros) {
                            if (livro.codigo == codDevolucao) {
                                encontradoDevolucao = true;
                                
                                livro.disponivel = true;
                                System.out.println("Livro devolvido com sucesso!");
                            }
                        }
                        
                        if (!encontradoDevolucao) {
                            System.out.println("Livro não encontrado.");
                        }
                    };
                    case 0 -> () -> System.out.println("Encerrando o sistema...");
                    default -> () -> System.out.println("Opção inválida.");
                };
                acao.run();
            } while (opcao != 0);
        }
    }
}