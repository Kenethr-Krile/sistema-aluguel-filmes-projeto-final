package projetofinalaluguel;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class ListaFuncao {

    private static BufferedReader abrirLeitor(String arquivo) throws IOException {
        return new BufferedReader(
                new InputStreamReader(new FileInputStream(arquivo), StandardCharsets.UTF_8));
    }

    private static void imprimirBlocoLocacao(int numero, String[] dados) {
        String status = dados.length >= 9 ? dados[8].trim() : "ALUGADO";
        System.out.println("\n----------------------------------------");
        System.out.printf("LOCACAO #%d [%s]\n", numero, status);
        System.out.println("----------------------------------------");
        System.out.printf("Cliente:        %s (Cod: %s)\n", dados[1].trim(), dados[0].trim());
        System.out.printf("Filme:          %s (Cod: %s)\n", dados[3].trim(), dados[2].trim());
        System.out.printf("Data Locacao:   %s\n", dados[4].trim());
        System.out.printf("Data Devolucao: %s (%s dia(s))\n", dados[5].trim(), dados[6].trim());
        System.out.printf("Valor Total:    R$ %s\n", dados[7].trim().replace(".", ","));
    }

    public static void listarLocacaoPorFilme(Scanner read) {
        System.out.print("Informe o codigo ou titulo do filme: ");
        String busca = Safely.getLine(read).toLowerCase();

        System.out.println("\n LOCACOES DO FILME: " + busca.toUpperCase());

        try (BufferedReader br = abrirLeitor("locacoes.txt")) {
            String linha;
            int contador = 0;

            while ((linha = br.readLine()) != null) {
                if (linha.trim().isEmpty()) {
                    continue;
                }

                String[] dados = linha.split(";");
                if (dados.length < 8) {
                    System.out.println("Registro invalido: " + linha);
                    continue;
                }

                boolean bateCodigo = dados[2].trim().equalsIgnoreCase(busca);
                boolean bateTitulo = dados[3].trim().toLowerCase().contains(busca);

                if (bateCodigo || bateTitulo) {
                    contador++;
                    imprimirBlocoLocacao(contador, dados);
                }
            }

            System.out.println("\n----------------------------------------");
            System.out.println("Total de locacoes encontradas: " + contador);
            System.out.println("========================================");

        } catch (IOException e) {
            System.out.println("Erro ao ler arquivo: " + e.getMessage());
        }
    }

    public static void listarLocacaoPorCliente(Scanner read) {
        System.out.print("Informe o codigo ou nome do cliente: ");
        String busca = Safely.getLine(read).toLowerCase();

        System.out.println("\n LOCACOES DO CLIENTE: " + busca.toUpperCase());

        try (BufferedReader br = abrirLeitor("locacoes.txt")) {
            String linha;
            int contador = 0;

            while ((linha = br.readLine()) != null) {
                if (linha.trim().isEmpty()) {
                    continue;
                }

                String[] dados = linha.split(";");
                if (dados.length < 8) {
                    System.out.println("Registro invalido: " + linha);
                    continue;
                }

                boolean bateCodigo = dados[0].trim().equalsIgnoreCase(busca);
                boolean bateNome = dados[1].trim().toLowerCase().contains(busca);

                if (bateCodigo || bateNome) {
                    contador++;
                    imprimirBlocoLocacao(contador, dados);
                }
            }

            System.out.println("\n----------------------------------------");
            System.out.println("Total de locacoes deste cliente: " + contador);
            System.out.println("========================================");

        } catch (IOException e) {
            System.out.println("Erro ao ler arquivo: " + e.getMessage());
        }
    }

    public static void listarLocacaoPorPeriodo(Scanner read) {
        System.out.print("Informe a data de inicio da busca (DD/MM/AAAA): ");
        String dataInicioStr = Safely.getLine(read);
        System.out.print("Informe a data de fim da busca (DD/MM/AAAA): ");
        String dataFimStr = Safely.getLine(read);

        System.out.println("\n RELATORIO DE LOCACOES POR PERIODO (" + dataInicioStr + " a " + dataFimStr + ")");

        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        try {
            LocalDate dataInicio = LocalDate.parse(dataInicioStr, formato);
            LocalDate dataFim = LocalDate.parse(dataFimStr, formato);

            try (BufferedReader br = abrirLeitor("locacoes.txt")) {
                String linha;
                int contador = 0;
                double faturamentoTotal = 0.0;

                while ((linha = br.readLine()) != null) {
                    if (linha.trim().isEmpty()) {
                        continue;
                    }

                    String[] dados = linha.split(";");
                    if (dados.length < 8) {
                        System.out.println("Registro invalido: " + linha);
                        continue;
                    }

                    try {
                        LocalDate dataRegistro = LocalDate.parse(dados[4].trim(), formato);

                        if (!dataRegistro.isBefore(dataInicio) && !dataRegistro.isAfter(dataFim)) {
                            contador++;
                            double valorLocacao = Double.parseDouble(dados[7].trim().replace(",", "."));
                            faturamentoTotal += valorLocacao;
                            imprimirBlocoLocacao(contador, dados);
                        }

                    } catch (DateTimeParseException | NumberFormatException e) {
                        System.out.println("Registro com data ou valor invalido: " + linha);
                    }
                }

                System.out.println("\n----------------------------------------");
                System.out.println("Total de locacoes no periodo: " + contador);
                System.out.printf("Faturamento total do periodo: R$ %.2f\n", faturamentoTotal);
                System.out.println("========================================");

            } catch (IOException e) {
                System.out.println("Erro ao ler arquivo: " + e.getMessage());
            }

        } catch (DateTimeParseException e) {
            System.out.println("Formato de data invalido! Utilize o padrao DD/MM/AAAA.");
        }
    }

    public static void listarFilmes() {
        System.out.println("\n CATALOGO DE FILMES");

        try (BufferedReader br = abrirLeitor("filmes.txt")) {
            String linha;
            int contador = 0;

            while ((linha = br.readLine()) != null) {
                if (linha.trim().isEmpty()) {
                    continue;
                }

                String[] dados = linha.split(";");
                if (dados.length != 8) {
                    System.out.println("Registro invalido: " + linha);
                    continue;
                }

                contador++;
                System.out.println("\n----------------------------------------");
                System.out.printf("FILME #%d\n", contador);
                System.out.println("----------------------------------------");
                System.out.printf("Codigo:       %s\n", dados[0].trim());
                System.out.printf("Titulo:       %s\n", dados[1].trim());
                System.out.printf("Ano:          %s\n", dados[2].trim());
                System.out.printf("Classificacao:%s anos\n", dados[3].trim());
                System.out.printf("Duracao:      %s minutos\n", dados[4].trim());
                System.out.printf("Genero:       %s\n", dados[5].trim());
                System.out.printf("Preco:        R$ %s\n", dados[6].trim().replace(".", ","));
                System.out.printf("Nota:         %s/10\n", dados[7].trim().replace(".", ","));
            }

            System.out.println("\n----------------------------------------");
            System.out.println("Total de filmes cadastrados: " + contador);
            System.out.println("========================================");

        } catch (IOException e) {
            System.out.println("Erro ao ler arquivo: " + e.getMessage());
        }
    }

    public static void listarClientes() {
        System.out.println("\n LISTA DE CLIENTES");

        try (BufferedReader br = abrirLeitor("clientes.txt")) {
            String linha;
            int contador = 0;

            while ((linha = br.readLine()) != null) {
                if (linha.trim().isEmpty()) {
                    continue;
                }

                String[] dados = linha.split(";");
                if (dados.length != 6) {
                    System.out.println("Registro invalido: " + linha);
                    continue;
                }

                contador++;
                System.out.println("\n----------------------------------------");
                System.out.printf("CLIENTE #%d\n", contador);
                System.out.println("----------------------------------------");
                System.out.printf("Codigo:       %s\n", dados[0].trim());
                System.out.printf("Nome:         %s\n", dados[1].trim());
                System.out.printf("CPF:          %s\n", dados[2].trim());
                System.out.printf("Idade:        %s anos\n", dados[3].trim());
                System.out.printf("Telefone:     %s\n", dados[4].trim());
                System.out.printf("Email:        %s\n", dados[5].trim());
            }

            System.out.println("\n----------------------------------------");
            System.out.println("Total de clientes cadastrados: " + contador);
            System.out.println("========================================");

        } catch (IOException e) {
            System.out.println("Erro ao ler arquivo: " + e.getMessage());
        }
    }

    public static void listarLocacao(Scanner read) {
        System.out.println("\n--- FILTRO DE LOCACOES ---");
        System.out.println("1 - Locacoes atuais (Alugadas / Pendentes)");
        System.out.println("2 - Locacoes devolvidas");
        System.out.println("3 - Todas (Historico completo)");
        System.out.print("Escolha uma opcao: ");

        int filtro = Safely.getInt(read);

        String tituloRelatorio;
        switch (filtro) {
            case 1:
                tituloRelatorio = "LOCACOES ATUAIS (EM ABERTO)";
                break;
            case 2:
                tituloRelatorio = "LOCACOES DEVOLVIDAS";
                break;
            case 3:
                tituloRelatorio = "HISTORICO GERAL DE LOCACOES";
                break;
            default:
                System.out.println("\nOpcao invalida! Retornando ao menu...");
                return;
        }

        System.out.println("\n " + tituloRelatorio);

        try (BufferedReader br = abrirLeitor("locacoes.txt")) {
            String linha;
            int contador = 0;

            while ((linha = br.readLine()) != null) {
                if (linha.trim().isEmpty()) {
                    continue;
                }

                String[] dados = linha.split(";");
                if (dados.length < 8) {
                    System.out.println("Registro invalido: " + linha);
                    continue;
                }

                String status = dados.length >= 9 ? dados[8].trim() : "ALUGADO";

                boolean exibir = (filtro == 1 && status.equalsIgnoreCase("ALUGADO"))
                        || (filtro == 2 && status.equalsIgnoreCase("DEVOLVIDO"))
                        || (filtro == 3);

                if (exibir) {
                    contador++;
                    imprimirBlocoLocacao(contador, dados);
                }
            }

            System.out.println("\n----------------------------------------");
            System.out.println("Total de registros encontrados: " + contador);
            System.out.println("========================================");

        } catch (IOException e) {
            System.out.println("Erro ao ler arquivo: " + e.getMessage());
        }
    }
}