package projetofinalaluguel;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Scanner;

public class CadastrarLocacao {

    private static final String ARQUIVO_FILMES = "filmes.txt";
    private static final String ARQUIVO_CLIENTES = "clientes.txt";
    private static final String ARQUIVO_LOCACOES = "locacoes.txt";
    private static final DateTimeFormatter FORMATO_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private static boolean filmeJaEstaAlugado(String codigoFilme) {
        if (!Files.exists(Paths.get(ARQUIVO_LOCACOES))) {
            return false;
        }

        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(new FileInputStream(ARQUIVO_LOCACOES), StandardCharsets.UTF_8))) {

            String linha;
            while ((linha = br.readLine()) != null) {
                if (linha.trim().isEmpty()) {
                    continue;
                }

                String[] dados = linha.split(";");
                if (dados.length >= 8) {
                    String codFilmeRegistro = dados[2].trim();
                    String status = dados.length >= 9 ? dados[8].trim() : "ALUGADO";

                    if (codFilmeRegistro.equalsIgnoreCase(codigoFilme.trim())
                            && status.equalsIgnoreCase("ALUGADO")) {
                        return true;
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Erro ao verificar disponibilidade do filme: " + e.getMessage());
        }

        return false;
    }

    public static void simularLocacao(Scanner read) {
        System.out.println("\n==================================");
        System.out.println("        SIMULAR LOCACAO");
        System.out.println("==================================");

        if (!Files.exists(Paths.get(ARQUIVO_FILMES))) {
            System.out.println("\nNenhum filme cadastrado no sistema!");
            return;
        }

        ListaFuncao.listarFilmes();

        System.out.print("\nDigite o codigo do filme: ");
        String codigoFilme = Safely.getLine(read);

        String linhaFilme = buscarPorColuna(ARQUIVO_FILMES, 0, codigoFilme);
        if (linhaFilme == null) {
            System.out.println("\nFilme nao encontrado!");
            return;
        }

        System.out.print("Quantidade de dias para locacao: ");
        int dias = Safely.getInt(read);
        if (dias <= 0) {
            System.out.println("Quantidade de dias invalida. Deve ser maior que zero.");
            return;
        }

        String[] dadosFilme = linhaFilme.split(";");
        double valorDiaria = extrairPreco(dadosFilme);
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

        if (!Files.exists(Paths.get(ARQUIVO_FILMES))) {
            System.out.println("\nNenhum filme cadastrado no sistema. Cadastre um filme antes de realizar a locacao.");
            return;
        }

        if (!Files.exists(Paths.get(ARQUIVO_CLIENTES))) {
            System.out.println("\nNenhum cliente cadastrado no sistema. Cadastre um cliente antes de realizar a locacao.");
            return;
        }

        // 1. Exibe catalogo de filmes e solicita o codigo
        ListaFuncao.listarFilmes();
        System.out.print("\nDigite o codigo do filme desejado: ");
        String codigoFilme = Safely.getLine(read);

        String linhaFilme = buscarPorColuna(ARQUIVO_FILMES, 0, codigoFilme);
        if (linhaFilme == null) {
            System.out.println("\nFilme nao encontrado com o codigo informado!");
            return;
        }

        // Bloqueia caso o filme ja esteja alugado por outro cliente
        if (filmeJaEstaAlugado(codigoFilme)) {
            System.out.println("\nINDISPONIVEL: Este filme ja esta alugado no momento e aguarda devolucao!");
            return;
        }

        // 2. Exibe lista de clientes e solicita o codigo
        ListaFuncao.listarClientes();
        System.out.print("\nDigite o codigo do cliente: ");
        String codigoCliente = Safely.getLine(read);

        String linhaCliente = buscarPorColuna(ARQUIVO_CLIENTES, 0, codigoCliente);
        if (linhaCliente == null) {
            System.out.println("\nCliente nao encontrado com o codigo informado!");
            return;
        }

        // 3. Solicita quantidade de dias
        System.out.print("\nPor quantos dias o cliente vai alugar o filme?: ");
        int dias = Safely.getInt(read);
        if (dias <= 0) {
            System.out.println("\nQuantidade de dias invalida! A locacao deve ter pelo menos 1 dia.");
            return;
        }

        String[] dadosFilme = linhaFilme.split(";");
        String[] dadosCliente = linhaCliente.split(";");

        double valorDiaria = extrairPreco(dadosFilme);
        double valorTotal = valorDiaria * dias;

        String codClienteFormatado = dadosCliente[0].trim();
        String nomeCliente = dadosCliente.length >= 2 ? dadosCliente[1].trim() : codClienteFormatado;
        String codFilmeFormatado = dadosFilme[0].trim();
        String tituloFilme = dadosFilme.length >= 2 ? dadosFilme[1].trim() : codFilmeFormatado;

        LocalDate hoje = LocalDate.now();
        LocalDate devolucao = hoje.plusDays(dias);
        String dataLocacaoStr = hoje.format(FORMATO_DATA);
        String dataDevolucaoStr = devolucao.format(FORMATO_DATA);

        // 4. Exibe o resumo para o usuario conferir os valores antes de confirmar
        System.out.println("\n==================================");
        System.out.println("        RESUMO DA LOCACAO");
        System.out.println("==================================");
        System.out.println("Cliente:         " + nomeCliente + " (Cod: " + codClienteFormatado + ")");
        System.out.println("Filme:           " + tituloFilme + " (Cod: " + codFilmeFormatado + ")");
        System.out.println("Data Locacao:    " + dataLocacaoStr);
        System.out.println("Data Devolucao:  " + dataDevolucaoStr + " (" + dias + " dia(s))");
        System.out.printf("Valor Diario:    R$ %.2f%n", valorDiaria);
        System.out.printf("Valor Total:     R$ %.2f%n", valorTotal);

        // 5. Pede confirmacao antes de gravar no arquivo
        if (!Confirmacao.confirmarAcao(read, "CONFIRMAR LOCACAO", "Deseja registrar esta locacao?")) {
            return;
        }

        // Padrao (9 colunas): codigoCliente;nomeCliente;codigoFilme;tituloFilme;dataLocacao;dataDevolucao;dias;valorTotal;status
        String locacao = String.format(Locale.US, "%s;%s;%s;%s;%s;%s;%d;%.2f;ALUGADO",
                codClienteFormatado,
                nomeCliente,
                codFilmeFormatado,
                tituloFilme,
                dataLocacaoStr,
                dataDevolucaoStr,
                dias,
                valorTotal);

        try (BufferedWriter bw = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(ARQUIVO_LOCACOES, true), StandardCharsets.UTF_8))) {

            bw.write(locacao);
            bw.newLine();

            System.out.println("\n==================================");
            System.out.println("   LOCACAO CADASTRADA COM SUCESSO!");
            System.out.println("==================================");

        } catch (IOException e) {
            System.out.println("Erro ao salvar locacao: " + e.getMessage());
        }
    }

    private static double extrairPreco(String[] dadosFilme) {
        if (dadosFilme.length >= 7) {
            try {
                return Double.parseDouble(dadosFilme[6].trim().replace(",", "."));
            } catch (NumberFormatException e) {
                System.out.println("Aviso: preco do filme invalido no arquivo, considerado como 0,00.");
            }
        }
        return 0.0;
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