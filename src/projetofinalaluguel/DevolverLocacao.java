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
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class DevolverLocacao {

    private static final String ARQUIVO_LOCACOES = "locacoes.txt";
    private static final DateTimeFormatter FORMATO_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final double MULTA_POR_DIA = 2.50;

    public static void devolverFilme(Scanner read) {
        System.out.println("\n==================================");
        System.out.println("        DEVOLVER FILME");
        System.out.println("==================================");

        if (!Files.exists(Paths.get(ARQUIVO_LOCACOES))) {
            System.out.println("\nNenhuma locacao registrada no sistema!");
            return;
        }

        List<String> linhasArquivo = new ArrayList<>();
        List<Integer> indicesAtivos = new ArrayList<>();

        // 1. Carrega todas as locacoes e identifica apenas as que estao com status ALUGADO
        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(new FileInputStream(ARQUIVO_LOCACOES), StandardCharsets.UTF_8))) {

            String linha;
            while ((linha = br.readLine()) != null) {
                if (linha.trim().isEmpty()) {
                    continue;
                }
                int indiceAtual = linhasArquivo.size();
                linhasArquivo.add(linha);

                String[] dados = linha.split(";");
                if (dados.length >= 8) {
                    String status = dados.length >= 9 ? dados[8].trim() : "ALUGADO";
                    if (status.equalsIgnoreCase("ALUGADO")) {
                        indicesAtivos.add(indiceAtual);
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("\nErro ao ler arquivo de locacoes: " + e.getMessage());
            return;
        }

        if (indicesAtivos.isEmpty()) {
            System.out.println("\nNao ha filmes alugados pendentes de devolucao no momento!");
            return;
        }

        // 2. Lista previamente todas as locacoes ativas para consulta
        System.out.println("\n--- LOCACOES ATIVAS (PENDENTES DE DEVOLUCAO) ---");
        for (int idx : indicesAtivos) {
            String[] d = linhasArquivo.get(idx).split(";");
            System.out.printf("Filme: [%s] %s | Cliente: [%s] %s | Prev. Devolucao: %s%n",
                    d[2].trim(), d[3].trim(), d[0].trim(), d[1].trim(), d[5].trim());
        }
        System.out.println("--------------------------------------------------");

        // 3. Solicita o codigo do filme a ser devolvido
        System.out.print("\nDigite o codigo do filme que esta sendo devolvido: ");
        String codigoFilme = Safely.getLine(read);

        int indiceSelecionado = -1;
        for (int idx : indicesAtivos) {
            String[] d = linhasArquivo.get(idx).split(";");
            if (d[2].trim().equalsIgnoreCase(codigoFilme.trim())) {
                indiceSelecionado = idx;
                break;
            }
        }

        if (indiceSelecionado == -1) {
            System.out.println("\nNenhuma locacao ativa encontrada para o codigo de filme informado!");
            return;
        }

        // 4. Calcula eventuais dias de atraso e multa
        String[] dadosLocacao = linhasArquivo.get(indiceSelecionado).split(";");
        String codCliente = dadosLocacao[0].trim();
        String nomeCliente = dadosLocacao[1].trim();
        String codFilme = dadosLocacao[2].trim();
        String tituloFilme = dadosLocacao[3].trim();
        String dataLocacaoStr = dadosLocacao[4].trim();
        String dataPrevistaStr = dadosLocacao[5].trim();
        int diasContratados = Integer.parseInt(dadosLocacao[6].trim());
        double valorOriginal = Double.parseDouble(dadosLocacao[7].trim().replace(",", "."));

        LocalDate hoje = LocalDate.now();
        long diasAtraso = 0;
        try {
            LocalDate dataPrevista = LocalDate.parse(dataPrevistaStr, FORMATO_DATA);
            if (hoje.isAfter(dataPrevista)) {
                diasAtraso = ChronoUnit.DAYS.between(dataPrevista, hoje);
            }
        } catch (DateTimeParseException e) {
            System.out.println("Aviso: data prevista invalida no registro; atraso considerado como 0 dias.");
        }

        double valorMulta = diasAtraso * MULTA_POR_DIA;
        double valorFinal = valorOriginal + valorMulta;

        // 5. Exibe resumo financeiro da devolucao ANTES de confirmar
        System.out.println("\n==================================");
        System.out.println("       RESUMO DA DEVOLUCAO");
        System.out.println("==================================");
        System.out.println("Cliente:          " + nomeCliente + " (Cod: " + codCliente + ")");
        System.out.println("Filme:            " + tituloFilme + " (Cod: " + codFilme + ")");
        System.out.println("Data Locacao:     " + dataLocacaoStr);
        System.out.println("Previsao Entrega: " + dataPrevistaStr);
        System.out.println("Data Devolucao:   " + hoje.format(FORMATO_DATA));
        System.out.printf("Valor Original:   R$ %.2f%n", valorOriginal);
        System.out.printf("Atraso:           %d dia(s) (Multa: R$ %.2f)%n", diasAtraso, valorMulta);
        System.out.printf("TOTAL A PAGAR:    R$ %.2f%n", valorFinal);

        // 6. Pede confirmacao antes de dar baixa no arquivo
        if (!Confirmacao.confirmarAcao(read, "CONFIRMAR DEVOLUCAO", "Confirmar o recebimento e baixa desta locacao?")) {
            return;
        }

        // 7. Atualiza o registro com o valor final (incluindo multa) e status DEVOLVIDO
        String registroAtualizado = String.format(Locale.US, "%s;%s;%s;%s;%s;%s;%d;%.2f;DEVOLVIDO",
                codCliente,
                nomeCliente,
                codFilme,
                tituloFilme,
                dataLocacaoStr,
                hoje.format(FORMATO_DATA),
                diasContratados,
                valorFinal);

        linhasArquivo.set(indiceSelecionado, registroAtualizado);

        try (BufferedWriter bw = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(ARQUIVO_LOCACOES, false), StandardCharsets.UTF_8))) {

            for (String linha : linhasArquivo) {
                bw.write(linha);
                bw.newLine();
            }

            System.out.println("\n==================================");
            System.out.println("  DEVOLUCAO REGISTRADA COM SUCESSO!");
            System.out.println("==================================");

        } catch (IOException e) {
            System.out.println("\nErro ao atualizar o arquivo de locacoes: " + e.getMessage());
        }
    }
}