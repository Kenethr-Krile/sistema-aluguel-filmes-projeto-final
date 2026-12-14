package projetofinalaluguel;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Scanner;

public class CadastrarLocacao {

    private static final String ARQUIVO_FILMES = "filmes.txt";
    private static final String ARQUIVO_CLIENTES = "clientes.txt";
    private static final String ARQUIVO_LOCACOES = "locacoes.txt";
    private static final DateTimeFormatter FORMATO_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public static void simularLocacao(Scanner read) {
        System.out.println("\n==================================");
        System.out.println("        SIMULAR LOCACAO");
        System.out.println("==================================");

        System.out.print("Digite o codigo do filme: ");
        String codigoFilme = Safely.getLine(read);

        String linhaFilme = buscarPorColuna(ARQUIVO_FILMES, 0, codigoFilme);
        if (linhaFilme == null) {
            System.out.println("\nFilme nao encontrado!");
            return;
        }

        System.out.print("Quantidade de dias para locacao: ");
        int dias = Safely.getInt(read);
        if (dias <= 0) {
            System.out.println("Quantidade de dias invalida.");
            return;
        }

        String[] dadosFilme = linhaFilme.split(";");
        double valorDiaria = 0.0;
        if (dadosFilme.length >= 7) {
            try {
                valorDiaria = Double.parseDouble(dadosFilme[6].trim().replace(",", "."));
            } catch (NumberFormatException e) {
                System.out.println("Aviso: preco do filme invalido no arquivo.");
            }
        }

        String tituloFilme = dadosFilme.length >= 2 ? dadosFilme[1].trim() : codigoFilme;
        double valorTotal = valorDiaria * dias;
        LocalDate dataDevolucao = LocalDate.now().plusDays(dias);

        System.out.println("\n--- RESUMO DA SIMULACAO ---");
        System.out.println("Filme:              " + tituloFilme + " (Cod: " + codigoFilme + ")");
        System.out.printf("Valor Diario:       R$ %.2f%n", valorDiaria);
        System.out.println("Dias:               " + dias);
        System.out.println("Previsao Devolucao: " + dataDevolucao.format(FORMATO_DATA));
        System.out.printf("Total Estimado:     R$ %.2f%n", valorTotal);
        System.out.println("---------------------------");
    }

    public static void cadastroLocacao(Scanner read) {
        System.out.println("\n==================================");
        System.out.println("       CADASTRAR LOCACAO");
        System.out.println("==================================");

        System.out.print("Digite o codigo do filme: ");
        String codigoFilme = Safely.getLine(read);

        System.out.print("Digite o codigo do cliente: ");
        String codigoCliente = Safely.getLine(read);

        // Busca filme pelo codigo (coluna 0 em filmes.txt)
        String linhaFilme = buscarPorColuna(ARQUIVO_FILMES, 0, codigoFilme);
        if (linhaFilme == null) {
            System.out.println("\nFilme nao encontrado com o codigo informado!");
            return;
        }

        // Busca cliente pelo codigo (coluna 0 em clientes.txt)
        String linhaCliente = buscarPorColuna(ARQUIVO_CLIENTES, 0, codigoCliente);
        if (linhaCliente == null) {
            System.out.println("\nCliente nao encontrado com o codigo informado!");
            return;
        }

        String[] dadosFilme = linhaFilme.split(";");
        String[] dadosCliente = linhaCliente.split(";");

        double valorLocacao = 0.0;
        if (dadosFilme.length >= 7) {
            try {
                valorLocacao = Double.parseDouble(dadosFilme[6].trim().replace(",", "."));
            } catch (NumberFormatException e) {
                System.out.println("Aviso: preco do filme invalido no arquivo, registrado como 0,00.");
            }
        }

        String codClienteFormatado = dadosCliente[0].trim();
        String nomeCliente = dadosCliente.length >= 2 ? dadosCliente[1].trim() : codClienteFormatado;
        String codFilmeFormatado = dadosFilme[0].trim();
        String tituloFilme = dadosFilme.length >= 2 ? dadosFilme[1].trim() : codFilmeFormatado;
        String dataFormatada = LocalDate.now().format(FORMATO_DATA);

        // Padrao: codigoCliente;nomeCliente;codigoFilme;tituloFilme;dd/MM/yyyy;valor
        String locacao = String.format(Locale.US, "%s;%s;%s;%s;%s;%.2f",
                codClienteFormatado,
                nomeCliente,
                codFilmeFormatado,
                tituloFilme,
                dataFormatada,
                valorLocacao);

        try (BufferedWriter bw = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(ARQUIVO_LOCACOES, true), StandardCharsets.UTF_8))) {

            bw.write(locacao);
            bw.newLine();

            System.out.println("\n==================================");
            System.out.println("   LOCACAO CADASTRADA COM SUCESSO!");
            System.out.println("==================================");
            System.out.println("Cliente:     " + nomeCliente + " (Cod: " + codClienteFormatado + ")");
            System.out.println("Filme:       " + tituloFilme + " (Cod: " + codFilmeFormatado + ")");
            System.out.println("Data:        " + dataFormatada);
            System.out.printf("Valor Total: R$ %.2f%n", valorLocacao);

        } catch (IOException e) {
            System.out.println("Erro ao salvar locacao: " + e.getMessage());
        }
    }

    public static String buscarPorColuna(String arquivo, int coluna, String valorBuscado) {
        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(new FileInputStream(arquivo), StandardCharsets.UTF_8))) {

            String linha;
            while ((linha = br.readLine()) != null) {
                if (linha.trim().isEmpty()) {
                    continue;
                }
                String[] dados = linha.split(";");
                if (dados.length > coluna && dados[coluna].trim().equalsIgnoreCase(valorBuscado.trim())) {
                    return linha;
                }
            }

        } catch (IOException e) {
            System.out.println("Erro ao consultar arquivo: " + e.getMessage());
        }

        return null;
    }
}