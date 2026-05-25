import java.util.ArrayList;
import java.util.Scanner;

class HeandsOnOO7 {
    int numero;
    String cliente;
    String item;
    double valor;
    String status;

    // Construtor
    public HeandsOnOO7(int numero, String cliente, String item, double valor) {
        this.numero = numero;
        this.cliente = cliente;
        this.item = item;
        this.valor = valor;
        this.status = "PENDENTE";
    }

    // Método para exibir pedido
    public void exibir() {
        System.out.println("Número: " + numero);
        System.out.println("Cliente: " + cliente);
        System.out.println("Item: " + item);
        System.out.println("Valor: R$ " + valor);
        System.out.println("Status: " + status);
        System.out.println("-----------------------------");
    }
}

@SuppressWarnings("unused")
class SistemaLanchonete {

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {
            ArrayList<HeandsOnOO7> pedidos = new ArrayList<>();
            
            int opcao;
            
            do {
                System.out.println("\n===== MENU =====");
                System.out.println("1 - Cadastrar pedido");
                System.out.println("2 - Listar pedidos");
                System.out.println("3 - Atualizar status de um pedido");
                System.out.println("4 - Buscar pedido pelo número");
                System.out.println("5 - Mostrar valor total dos pedidos");
                System.out.println("0 - Sair");
                System.out.print("Escolha: ");
                
                opcao = sc.nextInt();
                sc.nextLine();
                
                switch (opcao) {
                    
                    case 1 -> {
                        // Cadastro
                        System.out.print("Número do pedido: ");
                        int numero = sc.nextInt();
                        sc.nextLine();
                        
                        System.out.print("Nome do cliente: ");
                        String cliente = sc.nextLine();
                        
                        System.out.print("Item pedido: ");
                        String item = sc.nextLine();
                        
                        System.out.print("Valor: ");
                        double valor = sc.nextDouble();
                        
                        HeandsOnOO7 novoPedido = new HeandsOnOO7(numero, cliente, item, valor);
                        pedidos.add(novoPedido);
                        
                        System.out.println("Pedido cadastrado com sucesso!");
                    }
                        
                    case 2 -> {
                        // Listar pedidos
                        if (pedidos.isEmpty()) {
                            System.out.println("Nenhum pedido cadastrado.");
                        } else {
                            System.out.println("\n=== LISTA DE PEDIDOS ===");
                            
                            for (HeandsOnOO7 p : pedidos) {
                                p.exibir();
                            }
                        }
                    }
                        
                    case 3 -> {
                        // Atualizar status
                        System.out.print("Digite o número do pedido: ");
                        int numStatus = sc.nextInt();
                        sc.nextLine();
                        
                        boolean encontradoStatus = false;
                        
                        for (HeandsOnOO7 p : pedidos) {
                            if (p.numero == numStatus) {
                                
                                encontradoStatus = true;
                                
                                System.out.println("Status atual: " + p.status);
                                
                                System.out.println("Novo status:");
                                System.out.println("1 - PENDENTE");
                                System.out.println("2 - PREPARANDO");
                                System.out.println("3 - FINALIZADO");
                                
                                int escolhaStatus = sc.nextInt();
                                
                                switch (escolhaStatus) {
                                    case 1:
                                        p.status = "PENDENTE";
                                        break;
                                    case 2:
                                        p.status = "PREPARANDO";
                                        break;
                                    case 3:
                                        p.status = "FINALIZADO";
                                        break;
                                    default:
                                        System.out.println("Opção inválida.");
                                }
                                
                                System.out.println("Status atualizado!");
                            }
                        }
                        
                        if (!encontradoStatus) {
                            System.out.println("Pedido não encontrado.");
                        }
                    }
                        
                    case 4 -> {
                        // Buscar pedido
                        System.out.print("Digite o número do pedido: ");
                        int numBusca = sc.nextInt();
                        
                        boolean encontradoBusca = false;
                        
                        for (HeandsOnOO7 p : pedidos) {
                            if (p.numero == numBusca) {
                                
                                encontradoBusca = true;
                                
                                System.out.println("\n=== PEDIDO ENCONTRADO ===");
                                p.exibir();
                            }
                        }
                        
                        if (!encontradoBusca) {
                            System.out.println("Pedido não encontrado.");
                        }
                    }
                        
                    case 5 -> {
                        // Valor total
                        double total = 0;
                        
                        for (HeandsOnOO7 p : pedidos) {
                            total += p.valor;
                        }
                        
                        System.out.println("Valor total dos pedidos: R$ " + total);
                    }
                        
                    case 0 -> System.out.println("Encerrando sistema...");
                        
                    default -> System.out.println("Opção inválida.");
                }
                
            } while (opcao != 0);
        }
    }
}