import java.io.FileWriter; // Importa a classe para escrever arquivos TXT
import java.io.IOException; // Importa a classe de tratamento de erros de arquivo
import java.util.ArrayList; // Importa a lista dinâmica ArrayList
import java.util.Scanner; // Importa o Scanner para leitura do teclado

public class Main { // Classe principal do programa

    public static void menuPrincipal() { // Método que mostra o menu principal

        System.out.println("\n================================="); // Linha decorativa
        System.out.println("      RESTAURANTE CAMARÕES"); // Título do sistema
        System.out.println("================================="); // Linha decorativa
        System.out.println("1 - Ver Cardápio"); // Opção 1
        System.out.println("2 - Ver Pedido"); // Opção 2
        System.out.println("0 - Sair"); // Opção 0
        System.out.println("================================="); // Linha decorativa
        System.out.print("Escolha uma opção: "); // Pede uma opção ao usuário
    }

    public static void cardapio() { // Método que exibe o cardápio
      
        System.out.println("\n============= CARDÁPIO ============="); // Título do cardápio

        System.out.println("\nPRATOS"); // Exibe o título da seção de pratos
        System.out.println("------------------------------------"); // Linha decorativa
        System.out.println("1 - Camarão Internacional   R$ 89.90"); // Produto 1
        System.out.println("2 - Moqueca de Camarão      R$ 75.00"); // Produto 2
        System.out.println("3 - Risoto de Camarão       R$ 68.50"); // Produto 3

        System.out.println("\nBEBIDAS"); // Exibe o título da seção de bebidas
        System.out.println("------------------------------------"); // Linha decorativa
        System.out.println("4 - Refrigerante            R$ 8.00"); // Produto 4
        System.out.println("5 - Suco Natural            R$ 12.00"); // Produto 5
        System.out.println("6 - Água Mineral            R$ 5.00"); // Produto 6

        System.out.println("\n7 - Ver Total"); // Opção para ver total
        System.out.println("0 - Voltar"); // Opção para voltar
        System.out.println("===================================="); // Linha decorativa
        System.out.print("Escolha uma opção: "); // Solicita uma opção ao usuário

    }

    public static double adicionarPedido(int opcao, int quantidade, ArrayList<String> pedidos) {
        // Método que adiciona pedidos e retorna o subtotal

        String nome = ""; // Variável para guardar nome do produto
        double preco = 0; // Variável para guardar preço do produto

        switch (opcao) { // Verifica qual produto foi escolhido

            case 1:
                nome = "Camarão Internacional"; // Define nome do produto
                preco = 89.90; // Define preço
                break;

            case 2:
                nome = "Moqueca de Camarão";
                preco = 75.00;
                break;

            case 3:
                nome = "Risoto de Camarão";
                preco = 68.50;
                break;

            case 4:
                nome = "Refrigerante";
                preco = 8.00;
                break;

            case 5:
                nome = "Suco Natural";
                preco = 12.00;
                break;

            case 6:
                nome = "Água Mineral";
                preco = 5.00;
                break;

            default:
                return 0; // Retorna 0 se a opção for inválida
        }

        double subtotal = preco * quantidade; // Calcula subtotal do pedido

        pedidos.add(quantidade + "x " + nome + " - R$ " + String.format("%.2f", subtotal));
        // Adiciona o pedido na lista

        System.out.println("Pedido adicionado com sucesso."); // Mensagem de confirmação

        return subtotal; // Retorna subtotal para somar ao total
    }

    public static void mostrarPedido(ArrayList<String> pedidos, double total) {
        // Método que exibe os pedidos feitos

        System.out.println("\n=========== PEDIDO ==========="); // Título da seção

        if (pedidos.isEmpty()) { // Verifica se não existe pedido

            System.out.println("Nenhum pedido realizado."); // Mensagem caso vazio
            return; // Encerra o método
        }

        for (String pedido : pedidos) { // Percorre toda lista de pedidos
            System.out.println(pedido); // Exibe cada pedido
        }

        System.out.println("--------------------------------"); // Linha decorativa
        System.out.printf("Valor total: R$ %.2f%n", total); // Exibe total formatado
    }

    public static void salvarTxt(ArrayList<String> pedidos, double total) {
        // Método responsável por salvar o pedido em TXT

        try { // Tenta executar o código

            FileWriter arquivo = new FileWriter("pedido_restaurante.txt");
            // Cria ou abre o arquivo TXT

            arquivo.write("=========== PEDIDO ===========\n");
            // Escreve título no arquivo

            for (String pedido : pedidos) { // Percorre lista de pedidos
                arquivo.write(pedido + "\n"); // Escreve pedido no arquivo
            }

            arquivo.write("--------------------------------\n");
            // Linha decorativa

            arquivo.write(String.format("Valor total: R$ %.2f%n", total));
            // Escreve valor total

            arquivo.close(); // Fecha e salva o arquivo

        } catch (IOException e) { // Captura possíveis erros

            System.out.println("Erro ao salvar arquivo."); // Mensagem de erro
        }
    }

    public static void main(String[] args) { // Método principal do programa

        Scanner scanner = new Scanner(System.in); // Cria Scanner para leitura

        int opcaoMenu; // Variável da opção do menu principal
        int opcaoPedido; // Variável da opção do cardápio
        double total = 0; // Variável do valor total

        ArrayList<String> pedidos = new ArrayList<>();
        // Lista para armazenar pedidos

        do { // Loop principal do sistema

            menuPrincipal(); // Mostra menu principal

            opcaoMenu = scanner.nextInt();
            // Recebe opção digitada pelo usuário

            switch (opcaoMenu) { // Verifica opção escolhida

                case 1: // Caso escolha ver cardápio

                    do { // Loop do cardápio

                        cardapio(); // Mostra cardápio

                        opcaoPedido = scanner.nextInt();
                        // Recebe opção do cardápio

                        if (opcaoPedido >= 1 && opcaoPedido <= 6) {
                            // Verifica se escolheu um produto válido

                            System.out.print("Quantidade: ");
                            // Solicita quantidade

                            int quantidade = scanner.nextInt();
                            // Recebe quantidade digitada

                            if (quantidade > 0) {
                                // Verifica se quantidade é válida

                                total += adicionarPedido(opcaoPedido, quantidade, pedidos);
                                // Adiciona pedido e soma no total

                            } else {

                                System.out.println("Quantidade inválida.");
                                // Mensagem caso quantidade seja inválida
                            }

                        } else if (opcaoPedido == 7) {
                            // Verifica se escolheu ver total

                            mostrarPedido(pedidos, total);
                            // Exibe pedidos e total

                        } else if (opcaoPedido != 0) {
                            // Verifica opção inválida

                            System.out.println("Opção inválida.");
                            // Exibe mensagem de erro
                        }

                    } while (opcaoPedido != 0);
                    // Repete até escolher voltar

                    break;

                case 2: // Caso escolha ver pedido

                    mostrarPedido(pedidos, total);
                    // Exibe pedidos

                    break;

                case 0: // Caso escolha sair

                    salvarTxt(pedidos, total);
                    // Salva pedido no TXT

                    System.out.println("\nPedido salvo em TXT.");
                    // Mensagem de sucesso

                    System.out.println("Obrigado por visitar o Restaurante Camarões.");
                    // Mensagem final

                    break;

                default: // Caso opção inválida

                    System.out.println("Opção inválida.");
                    // Exibe erro
            }

        } while (opcaoMenu != 0);
        // Sistema continua até escolher sair

        scanner.close();
        // Fecha Scanner
    }
}