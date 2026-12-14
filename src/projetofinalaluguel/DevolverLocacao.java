package projetofinalaluguel;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Locale;
import java.util.Scanner;

public class DevolverLocacao {

    private static final String ARQUIVO_LOCACOES = "locacoes.txt";
    private static final String ARQUIVO_TEMP = "locacoes_temp.txt";
    private static final DateTimeFormatter FORMATO_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final double MULTA_POR_DIA = 2.50; // Taxa diaria por atraso

    public static void devolverFilme(Scanner read) {
        System.out.println("\n==================================");
        System.out.println("        DEVOLVER FILME");
        System.out.println("==================================");

        Path arquivo = Paths.get(ARQUIVO_LOCACOES);
        Path temporario = Paths.get(ARQUIVO_TEMP);

        if (!Files.exists(arquivo)) {
            System.out.println("\nNenhuma locacao registrada no sistema.");
            return;
        }

        // 1. Exibe todas as locacoes ativas (ALUGADO) antes de pedir os codigos
        int pendentes = listarLocacoesAtivas(arquivo);
        if (pendentes == 0) {
            System.out.println("\nNao ha nenhum filme pendente de devolucao no momento!");
            return;
        }

        System.out.print("\nDigite o codigo do cliente: ");
        String codCliente = Safely.getLine(read);

        System.out.print("Digite o codigo do filme: ");
        String codFilme = Safely.getLine(read);

        boolean encontrada = false;
        LocalDate hoje = LocalDate.now();

        try (BufferedReader br = Files.newBufferedReader(arquivo, StandardCharsets.UTF_8);
             BufferedWriter bw = Files.newBufferedWriter(temporario, StandardCharsets.UTF_8)) {

            String linha;
            while ((linha = br.readLine()) != null) {
                if (linha.trim().isEmpty()) {
                    continue;
                }

                String[] dados = linha.split(";");
                String statusAtual = dados.length >= 9 ? dados[8].trim() : "ALUGADO";

                if (!encontrada
                        && dados.length >= 8
                        && dados[0].trim().equalsIgnoreCase(codCliente)
                        && dados[2].trim().equalsIgnoreCase(codFilme)
                        && statusAtual.equalsIgnoreCase("ALUGADO")) {

                    encontrada = true;
                    LocalDate dataPrevista = LocalDate.parse(dados[5].trim(), FORMATO_DATA);
                    double valorOriginal = Double.parseDouble(dados[7].trim().replace(",", "."));
                    double valorMulta = 0.0;
                    long diasAtraso = 0;

                    if (hoje.isAfter(dataPrevista)) {
                        diasAtraso = ChronoUnit.DAYS.between(dataPrevista, hoje);
                        valorMulta = diasAtraso * MULTA_POR_DIA;
                    }

                    double valorFinal = valorOriginal + valorMulta;

                    // Grava a linha atualizada com status DEVOLVIDO (9 colunas)
                    String linhaAtualizada = String.format(Locale.US, "%s;%s;%s;%s;%s;%s;%s;%.2f;DEVOLVIDO",
                            dados[0].trim(),
                            dados[1].trim(),
                            dados[2].trim(),
                            dados[3].trim(),
                            dados[4].trim(),
                            dados[5].trim(),
                            dados[6].trim(),
                            valorFinal);

                    bw.write(linhaAtualizada);
                    bw.newLine();

                    System.out.println("\n==================================");
                    System.out.println("   DEVOLUCAO REGISTRADA!");
                    System.out.println("==================================");
                    System.out.println("Cliente:          " + dados[1].trim() + " (Cod: " + dados[0].trim() + ")");
                    System.out.println("Filme:            " + dados[3].trim() + " (Cod: " + dados[2].trim() + ")");
                    System.out.println("Data Devolucao:   " + hoje.format(FORMATO_DATA));
                    if (diasAtraso > 0) {
                        System.out.println("Dias em atraso:   " + diasAtraso + " dia(s)");
                        System.out.printf("Multa aplicada:   R$ %.2f%n", valorMulta);
                    } else {
                        System.out.println("Status prazo:     Devolvido no prazo (sem multa)");
                    }
                    System.out.printf("Valor Final Pago: R$ %.2f%n", valorFinal);

                } else {
                    bw.write(linha);
                    bw.newLine();
                }
            }

        } catch (IOException e) {
            System.out.println("Erro ao processar devolucao: " + e.getMessage());
            return;
        }

        try {
            if (encontrada) {
                Files.move(temporario, arquivo, StandardCopyOption.REPLACE_EXISTING);
            } else {
                Files.deleteIfExists(temporario);
                System.out.println("\nNenhuma locacao ativa encontrada para o cliente e filme informados.");
            }
        } catch (IOException e) {
            System.out.println("Erro ao atualizar arquivo de locacoes: " + e.getMessage());
        }
    }

    private static int listarLocacoesAtivas(Path arquivo) {
        System.out.println("\n--- LOCACOES PENDENTES DE DEVOLUCAO ---");
        int contador = 0;

        try (BufferedReader br = Files.newBufferedReader(arquivo, StandardCharsets.UTF_8)) {
            String linha;
            while ((linha = br.readLine()) != null) {
                if (linha.trim().isEmpty()) {
                    continue;
                }

                String[] dados = linha.split(";");
                if (dados.length < 8) {
                    continue;
                }

                String status = dados.length >= 9 ? dados[8].trim() : "ALUGADO";
                if (status.equalsIgnoreCase("ALUGADO")) {
                    contador++;
                    System.out.printf("%d. Cliente: %s (Cod: %s) | Filme: %s (Cod: %s) | Prev. Devolucao: %s | Valor: R$ %s%n",
                            contador,
                            dados[1].trim(),
                            dados[0].trim(),
                            dados[3].trim(),
                            dados[2].trim(),
                            dados[5].trim(),
                            dados[7].trim().replace(".", ","));
                }
            }
        } catch (IOException e) {
            System.out.println("Erro ao listar locacoes pendentes: " + e.getMessage());
        }

        System.out.println("---------------------------------------");
        return contador;
    }
}