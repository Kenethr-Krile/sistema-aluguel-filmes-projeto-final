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

    public static void listarLocacaoPorFilme(Scanner read) {
        System.out.print("Informe o titulo (ou parte do titulo) do filme: ");
        String filmeBusca = Safely.getLine(read).toLowerCase();

        System.out.println("\n LOCACOES DO FILME: " + filmeBusca.toUpperCase());

        String arquivo = "locacoes.txt";

        try (BufferedReader br = abrirLeitor(arquivo)) {
            String linha;
            int contador = 0;

            while ((linha = br.readLine()) != null) {
                if (linha.trim().isEmpty()) {
                    continue;
                }

                String[] dados = linha.split(";");
                if (dados.length != 4) {
                    System.out.println("Registro invalido: " + linha);
                    continue;
                }

                if (dados[1].trim().toLowerCase().contains(filmeBusca)) {
                    contador++;
                    System.out.println("\n----------------------------------------");
                    System.out.printf("LOCACAO #%d\n", contador);
                    System.out.println("----------------------------------------");
                    System.out.printf("CPF Cliente:  %s\n", dados[0].trim());
                    System.out.printf("Filme:        %s\n", dados[1].trim());
                    System.out.printf("Data:         %s\n", dados[2].trim());
                    System.out.printf("Valor Total:  R$ %s\n", dados[3].trim().replace(".", ","));
                }
            }

            System.out.println("\n----------------------------------------");
            System.out.println("Total de locacoes encontradas: " + contador);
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

        String arquivo = "locacoes.txt";
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        try {
            LocalDate dataInicio = LocalDate.parse(dataInicioStr, formato);
            LocalDate dataFim = LocalDate.parse(dataFimStr, formato);

            try (BufferedReader br = abrirLeitor(arquivo)) {
                String linha;
                int contador = 0;
                double faturamentoTotal = 0.0;

                while ((linha = br.readLine()) != null) {
                    if (linha.trim().isEmpty()) {
                        continue;
                    }

                    String[] dados = linha.split(";");
                    if (dados.length != 4) {
                        System.out.println("Registro invalido: " + linha);
                        continue;
                    }

                    try {
                        LocalDate dataRegistro = LocalDate.parse(dados[2].trim(), formato);

                        if (!dataRegistro.isBefore(dataInicio) && !dataRegistro.isAfter(dataFim)) {
                            contador++;
                            double valorLocacao = Double.parseDouble(dados[3].trim().replace(",", "."));
                            faturamentoTotal += valorLocacao;

                            System.out.println("\n----------------------------------------");
                            System.out.printf("LOCACAO #%d\n", contador);
                            System.out.println("----------------------------------------");
                            System.out.printf("CPF Cliente:  %s\n", dados[0].trim());
                            System.out.printf("Filme:        %s\n", dados[1].trim());
                            System.out.printf("Data:         %s\n", dados[2].trim());
                            System.out.printf("Valor Total:  R$ %.2f\n", valorLocacao);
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
        String arquivo = "filmes.txt";

        try (BufferedReader br = abrirLeitor(arquivo)) {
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
        String arquivo = "clientes.txt";

        try (BufferedReader br = abrirLeitor(arquivo)) {
            String linha;
            int contador = 0;

            while ((linha = br.readLine()) != null) {
                if (linha.trim().isEmpty()) {
                    continue;
                }

                String[] dados = linha.split(";");
                if (dados.length != 5) {
                    System.out.println("Registro invalido: " + linha);
                    continue;
                }

                contador++;
                System.out.println("\n----------------------------------------");
                System.out.printf("CLIENTE #%d\n", contador);
                System.out.println("----------------------------------------");
                System.out.printf("Nome:         %s\n", dados[0].trim());
                System.out.printf("CPF:          %s\n", dados[1].trim());
                System.out.printf("Idade:        %s anos\n", dados[2].trim());
                System.out.printf("Telefone:     %s\n", dados[3].trim());
                System.out.printf("Email:        %s\n", dados[4].trim());
            }

            System.out.println("\n----------------------------------------");
            System.out.println("Total de clientes cadastrados: " + contador);
            System.out.println("========================================");

        } catch (IOException e) {
            System.out.println("Erro ao ler arquivo: " + e.getMessage());
        }
    }

    public static void listarLocacaoPorCliente(Scanner read) {
        System.out.print("Informe o CPF do Cliente a ser buscado: ");
        String cpfBusca = Safely.getLine(read);

        System.out.println("\n LOCACOES DO CLIENTE (CPF: " + cpfBusca + ")");
        String arquivo = "locacoes.txt";

        try (BufferedReader br = abrirLeitor(arquivo)) {
            String linha;
            int contador = 0;

            while ((linha = br.readLine()) != null) {
                if (linha.trim().isEmpty()) {
                    continue;
                }

                String[] dados = linha.split(";");
                if (dados.length != 4) {
                    System.out.println("Registro invalido: " + linha);
                    continue;
                }

                if (dados[0].trim().equalsIgnoreCase(cpfBusca)) {
                    contador++;
                    System.out.println("\n----------------------------------------");
                    System.out.printf("LOCACAO #%d\n", contador);
                    System.out.println("----------------------------------------");
                    System.out.printf("CPF Cliente:  %s\n", dados[0].trim());
                    System.out.printf("Filme:        %s\n", dados[1].trim());
                    System.out.printf("Data:         %s\n", dados[2].trim());
                    System.out.printf("Valor Total:  R$ %s\n", dados[3].trim().replace(".", ","));
                }
            }

            System.out.println("\n----------------------------------------");
            System.out.println("Total de locacoes deste cliente: " + contador);
            System.out.println("========================================");

        } catch (IOException e) {
            System.out.println("Erro ao ler arquivo: " + e.getMessage());
        }
    }

    public static void listarLocacao() {
        System.out.println("\n HISTORICO GERAL DE LOCACOES");
        String arquivo = "locacoes.txt";

        try (BufferedReader br = abrirLeitor(arquivo)) {
            String linha;
            int contador = 0;

            while ((linha = br.readLine()) != null) {
                if (linha.trim().isEmpty()) {
                    continue;
                }

                String[] dados = linha.split(";");
                if (dados.length != 4) {
                    System.out.println("Registro invalido: " + linha);
                    continue;
                }

                contador++;
                System.out.println("\n----------------------------------------");
                System.out.printf("LOCACAO #%d\n", contador);
                System.out.println("----------------------------------------");
                System.out.printf("CPF Cliente:  %s\n", dados[0].trim());
                System.out.printf("Filme:        %s\n", dados[1].trim());
                System.out.printf("Data:         %s\n", dados[2].trim());
                System.out.printf("Valor Total:  R$ %s\n", dados[3].trim().replace(".", ","));
            }

            System.out.println("\n----------------------------------------");
            System.out.println("Total de locacoes registradas: " + contador);
            System.out.println("========================================");

        } catch (IOException e) {
            System.out.println("Erro ao ler arquivo: " + e.getMessage());
        }
    }
}