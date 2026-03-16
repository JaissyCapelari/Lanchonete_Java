import java.io.*;
import java.util.*;

public class Lanchonete {

    static Scanner sc = new Scanner(System.in);
    static final String ARQ_PRODUTOS = "produtos.txt";
    static final String ARQ_VENDAS = "vendas.txt";

    public static void main(String[] args) {

        System.out.println("=================================");
        System.out.println("  SISTEMA DE LANCHONETE ");
        System.out.println("=================================");

        int opcao;

        do {
            System.out.println("\n1 - Iniciar comanda");
            System.out.println("2 - Sair");
            System.out.print("Escolha: ");
            opcao = Integer.parseInt(sc.nextLine());

            if (opcao == 1) {
                iniciarComanda();
            }

        } while (opcao != 2);

        System.out.println("Sistema encerrado.");
    }

    public static void iniciarComanda() {

        List<String> produtos = lerArquivo(ARQ_PRODUTOS);
        List<String> itensComprados = new ArrayList<>();

        System.out.print("\nNome do cliente: ");
        String cliente = sc.nextLine();

        double total = 0;

        while (true) {

            System.out.println("\n------ CARDÁPIO ------");

            for (String p : produtos) {
                System.out.println(p);
            }

            System.out.println("----------------------");
            System.out.print("Digite o código do produto ou F para finalizar: ");
            String codigo = sc.nextLine();

            if (codigo.equalsIgnoreCase("F")) {
                break;
            }

            boolean achou = false;

            for (String p : produtos) {

                String[] partes = p.split("\\|");

                String cod = partes[0].trim();
                String nome = partes[1].trim();
                double preco = Double.parseDouble(partes[2].trim());

                if (cod.equals(codigo)) {

                    total += preco;
                    itensComprados.add(nome);

                    System.out.println("✔ Produto adicionado: " + nome);
                    System.out.println("Total parcial: R$ " + String.format("%.2f", total));

                    achou = true;
                }
            }

            if (!achou) {
                System.out.println("Código não encontrado.");
            }
        }

        if (total > 0) {

            int codigoVenda = lerArquivo(ARQ_VENDAS).size() + 1;

            String venda = String.format("%02d | %s | %.2f", codigoVenda, cliente, total);
            salvarVenda(venda);

            System.out.println("\n======= RESUMO DA COMANDA =======");

            for (String item : itensComprados) {
                System.out.println("- " + item);
            }

            System.out.println("-------------------------------");
            System.out.println("Total: R$ " + String.format("%.2f", total));
            System.out.println("Venda registrada com sucesso!");

        } else {
            System.out.println("Nenhum produto selecionado.");
        }
    }

    public static List<String> lerArquivo(String nomeArquivo) {

        List<String> linhas = new ArrayList<>();

        try {

            File arquivo = new File(nomeArquivo);

            if (!arquivo.exists()) {
                arquivo.createNewFile();
            }

            Scanner leitor = new Scanner(arquivo);

            while (leitor.hasNextLine()) {
                linhas.add(leitor.nextLine());
            }

            leitor.close();

        } catch (Exception e) {
            System.out.println("Erro ao ler arquivo.");
        }

        return linhas;
    }

    public static void salvarVenda(String venda) {

        try {

            FileWriter fw = new FileWriter(ARQ_VENDAS, true);
            fw.write(venda + "\n");
            fw.close();

        } catch (Exception e) {
            System.out.println("Erro ao salvar venda.");
        }
    }
}