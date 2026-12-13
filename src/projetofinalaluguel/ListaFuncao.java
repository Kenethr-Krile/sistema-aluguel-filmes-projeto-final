package projetofinalaluguel;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class ListaFuncao {

    public static void listarLocacaoPorPeriodo() {
        Scanner read = new Scanner(System.in);
        String dataInicioStr, dataFimStr;
        
        
        System.out.printf("Informe a data de inicio da busca:");
        dataInicioStr = Safely.getLine(read);
        System.out.printf("Informe a data de fim da busca:");
        dataFimStr = Safely.getLine(read);
        
        System.out.println("\n RELATORIO DE LOCACOES POR PERIODO (" + dataInicioStr + " a " + dataFimStr + ")");

        String arquivo = "locacoes.txt";
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        try {
            LocalDate dataInicio = LocalDate.parse(dataInicioStr, formato);
            LocalDate dataFim = LocalDate.parse(dataFimStr, formato);

            try (BufferedReader br = new BufferedReader(
                    new FileReader(arquivo))) {

                String linha;
                int contador = 0;
                double faturamentoTotal = 0.0;

                while ((linha = br.readLine()) != null) {

                    String[] dados = linha.split(";");

                    if (dados.length != 4) {
                        System.out.println("Registro invalido: " + linha);
                        continue;
                    }

                    try {
                        LocalDate dataRegistro = LocalDate.parse(dados[2], formato);

                        // Verifica se a data está dentro do intervalo (inclusive dataInicio e dataFim)
                        if (!dataRegistro.isBefore(dataInicio) && !dataRegistro.isAfter(dataFim)) {
                            contador++;

                            // Substitui vírgula por ponto caso o valor tenha sido salvo com vírgula
                            double valorLocacao = Double.parseDouble(dados[3].replace(",", "."));
                            faturamentoTotal += valorLocacao;

                            System.out.println("\n----------------------------------------");
                            System.out.printf("LOCACAO #%d\n", contador);
                            System.out.println("----------------------------------------");

                            System.out.printf("CPF Cliente:  %s\n", dados[0]);
                            System.out.printf("Filme:        %s\n", dados[1]);
                            System.out.printf("Data:         %s\n", dados[2]);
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

        try (BufferedReader br = new BufferedReader(
                new FileReader(arquivo))) {

            String linha;
            int contador = 0;

            while ((linha = br.readLine()) != null) {

                String[] dados = linha.split(";");

                // Verifica se o registro possui os 7 campos
                if (dados.length != 7) {
                    System.out.println("Registro invalido: " + linha);
                    continue;
                }

                contador++;

                System.out.println("\n----------------------------------------");
                System.out.printf("FILME #%d\n", contador);
                System.out.println("----------------------------------------");

                System.out.printf("Titulo:       %s\n", dados[0]);
                System.out.printf("Ano:          %s\n", dados[1]);
                System.out.printf("Classificacao:%s anos\n", dados[2]);
                System.out.printf("Duracao:      %s minutos\n", dados[3]);
                System.out.printf("Genero:       %s\n", dados[4]);
                System.out.printf("Nota:         %s/10\n", dados[5]);
                System.out.printf("Preco:        R$ %s\n", dados[6]);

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

        try (BufferedReader br = new BufferedReader(
                new FileReader(arquivo))) {

            String linha;
            int contador = 0;

            while ((linha = br.readLine()) != null) {

                String[] dados = linha.split(";");

                // Verifica se o registro possui os 5 campos
                if (dados.length != 5) {
                    System.out.println("Registro invalido: " + linha);
                    continue;
                }

                contador++;

                System.out.println("\n----------------------------------------");
                System.out.printf("CLIENTE #%d\n", contador);
                System.out.println("----------------------------------------");

                System.out.printf("Nome:         %s\n", dados[0]);
                System.out.printf("CPF:          %s\n", dados[1]);
                System.out.printf("Idade:        %s anos\n", dados[2]);
                System.out.printf("Telefone:     %s\n", dados[3]);
                System.out.printf("Email:        %s\n", dados[4]);
            }

            System.out.println("\n----------------------------------------");
            System.out.println("Total de clientes cadastrados: " + contador);
            System.out.println("========================================");

        } catch (IOException e) {
            System.out.println("Erro ao ler arquivo: " + e.getMessage());
        }
    }

    public static void listarLocacaoPorCliente() {
        Scanner read = new Scanner(System.in);
        String cpfBusca;
        
        System.out.printf("Informe o CPF do Cliente a ser buscado:");
        cpfBusca = Safely.getLine(read);
        
        System.out.println("\n LOCACOES DO CLIENTE (CPF: " + cpfBusca + ")");

        String arquivo = "locacoes.txt";

        try (BufferedReader br = new BufferedReader(
                new FileReader(arquivo))) {

            String linha;
            int contador = 0;

            while ((linha = br.readLine()) != null) {

                String[] dados = linha.split(";");

                // Verifica se o registro possui os 4 campos
                if (dados.length != 4) {
                    System.out.println("Registro invalido: " + linha);
                    continue;
                }

                // Filtra apenas as locacoes do CPF informado
                if (dados[0].equalsIgnoreCase(cpfBusca)) {
                    contador++;

                    System.out.println("\n----------------------------------------");
                    System.out.printf("LOCACAO #%d\n", contador);
                    System.out.println("----------------------------------------");

                    System.out.printf("CPF Cliente:  %s\n", dados[0]);
                    System.out.printf("Filme:        %s\n", dados[1]);
                    System.out.printf("Data:         %s\n", dados[2]);
                    System.out.printf("Valor Total:  R$ %s\n", dados[3]);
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

        try (BufferedReader br = new BufferedReader(
                new FileReader(arquivo))) {

            String linha;
            int contador = 0;

            while ((linha = br.readLine()) != null) {

                String[] dados = linha.split(";");

                // Verifica se o registro possui os 4 campos
                if (dados.length != 4) {
                    System.out.println("Registro invalido: " + linha);
                    continue;
                }

                contador++;

                System.out.println("\n----------------------------------------");
                System.out.printf("LOCACAO #%d\n", contador);
                System.out.println("----------------------------------------");

                System.out.printf("CPF Cliente:  %s\n", dados[0]);
                System.out.printf("Filme:        %s\n", dados[1]);
                System.out.printf("Data:         %s\n", dados[2]);
                System.out.printf("Valor Total:  R$ %s\n", dados[3]);
            }

            System.out.println("\n----------------------------------------");
            System.out.println("Total de locacoes registradas: " + contador);
            System.out.println("========================================");

        } catch (IOException e) {
            System.out.println("Erro ao ler arquivo: " + e.getMessage());
        }
    }
}
