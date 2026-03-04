import java.util.Scanner;
public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Produto[] produtos = new Produto[100];
        int quantidadeProdutos = 0;
        boolean sair = false;
        while (!sair) {
            System.out.println("\n===== MENU PRINCIPAL =====");
            System.out.println("1 - Adicionar produto");
            System.out.println("2 - Consultar produtos");
            System.out.println("3 - Sair");
            System.out.print("Escolha uma opção: ");
            int opcao = scanner.nextInt();
            scanner.nextLine();
            switch (opcao) {
                case 1:
                    if (quantidadeProdutos < 100) {
                        System.out.print("Nome do produto: ");
                        String nome = scanner.nextLine();
                        System.out.print("Preço do produto: ");
                        double preco = scanner.nextDouble();
                        scanner.nextLine();
                        produtos[quantidadeProdutos] = new Produto(nome, preco);
                        quantidadeProdutos++;
                        System.out.println("\nProduto adicionado com sucesso!");
                    } else {
                        System.out.println("Limite máximo de produtos atingido!");
                    }
                    break;
                case 2:
                    if (quantidadeProdutos == 0) {
                        System.out.println("\nNenhum produto cadastrado ainda!");
                    } else {
                        System.out.println("\n=== LISTA DE PRODUTOS ===");
                        for (int i = 0; i < quantidadeProdutos; i++) {
                            produtos[i].exibir();
                        }
                    }
                    break;
                case 3:
                    sair = true;
                    System.out.println("\nEncerrando o sistema...");
                    break;
                default:
                    System.out.println("\nOpção inválida! Tente novamente.");
            }
        }
        scanner.close();
    }
}