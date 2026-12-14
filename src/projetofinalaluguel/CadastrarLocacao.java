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

    public static void cadastroLocacao() {
        Scanner read = new Scanner(System.in);

        System.out.println("\n==================================");
        System.out.println("       CADASTRAR LOCACAO");
        System.out.println("==================================");

        System.out.print("Digite o codigo do filme: ");
        String codigoFilme = Safely.getLine(read);

        System.out.print("Digite o CPF ou codigo do cliente: ");
        String identificadorCliente = Safely.getLine(read);

        // Busca filme pelo codigo (coluna 0 em filmes.txt)
        String linhaFilme = buscarPorColuna(ARQUIVO_FILMES, 0, codigoFilme);
        if (linhaFilme == null) {
            System.out.println("\nFilme nao encontrado!");
            return;
        }

        // Busca cliente pelo CPF (coluna 1, conforme ListaFuncao.listarClientes) ou coluna 0
        String linhaCliente = buscarPorColuna(ARQUIVO_CLIENTES, 1, identificadorCliente);
        if (linhaCliente == null) {
            linhaCliente = buscarPorColuna(ARQUIVO_CLIENTES, 0, identificadorCliente);
        }
        if (linhaCliente == null) {
            System.out.println("\nCliente nao encontrado!");
            return;
        }

        String[] dadosFilme = linhaFilme.split(";");
        String[] dadosCliente = linhaCliente.split(";");

        // Em CadastrarFilmes: 0=codigo, 1=titulo, ..., 6=preco
        double valorLocacao = 0.0;
        if (dadosFilme.length >= 7) {
            try {
                valorLocacao = Double.parseDouble(dadosFilme[6].trim().replace(",", "."));
            } catch (NumberFormatException e) {
                System.out.println("Aviso: preco do filme invalido no arquivo, registrado como 0,00.");
            }
        }

        // Em ListaFuncao.listarClientes: 0=nome, 1=cpf
        String cpfCliente = dadosCliente.length >= 2 ? dadosCliente[1].trim() : dadosCliente[0].trim();
        String tituloFilme = dadosFilme.length >= 2 ? dadosFilme[1].trim() : codigoFilme;
        String dataFormatada = LocalDate.now().format(FORMATO_DATA);

        // Padrao compativel com ListaFuncao: cpf;filme;dd/MM/yyyy;valor
        String locacao = String.format(Locale.US, "%s;%s;%s;%.2f",
                cpfCliente,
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
            System.out.println("Cliente (CPF): " + cpfCliente);
            System.out.println("Filme:         " + tituloFilme + " (" + codigoFilme + ")");
            System.out.println("Data:          " + dataFormatada);
            System.out.printf("Valor Total:   R$ %.2f%n", valorLocacao);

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