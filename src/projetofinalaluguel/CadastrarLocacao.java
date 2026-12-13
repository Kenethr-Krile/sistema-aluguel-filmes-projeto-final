
package projetofinalaluguel;

import java.util.Scanner;
import java.io.*;
import java.time.LocalDate;

public class CadastrarLocacao {

    public static void cadastroLocacao(String[] args) {

        Scanner read = new Scanner(System.in);

        System.out.println("\n==================================");
        System.out.println("       CADASTRAR LOCACAO");
        System.out.println("==================================");

        System.out.print("Digite o codigo do filme: ");
        String codigoFilme = read.nextLine();

        System.out.print("Digite o codigo do cliente: ");
        String codigoCliente = read.nextLine();

        // Verificar se o filme existe
        String filme = buscarCadastro("filmes.txt", codigoFilme);

        if (filme == null) {
            System.out.println("\nFilme nao encontrado!");
            return;
        }

        // Verificar se o cliente existe
        String cliente = buscarCadastro("clientes.txt", codigoCliente);

        if (cliente == null) {
            System.out.println("\nCliente nao encontrado!");
            return;
        }

        // Registrar a data da locacao
        String data = LocalDate.now().toString();

        // Criar o registro da locacao
        String locacao = codigoFilme + ";" +
                         codigoCliente + ";" +
                         data;

        // Salvar no arquivo
        try (BufferedWriter bw = new BufferedWriter(
                new FileWriter("locacoes.txt", true))) {

            bw.write(locacao);
            bw.newLine();

            System.out.println("\n==================================");
            System.out.println("   LOCACAO CADASTRADA COM SUCESSO!");
            System.out.println("==================================");

            System.out.println("Codigo do filme: " + codigoFilme);
            System.out.println("Codigo do cliente: " + codigoCliente);
            System.out.println("Data da locacao: " + data);

        } catch (IOException e) {

            System.out.println("Erro ao salvar locacao: " + e.getMessage());

        }

    }

    // Metodo para procurar filme ou cliente pelo codigo
    public static String buscarCadastro(String arquivo, String codigo) {

        try (BufferedReader br = new BufferedReader(
                new FileReader(arquivo))) {

            String linha;

            while ((linha = br.readLine()) != null) {

                String[] dados = linha.split(";");

                if (dados.length > 0 &&
                    dados[0].trim().equals(codigo.trim())) {

                    return linha;
                }
            }

        } catch (IOException e) {

            System.out.println("Erro ao consultar arquivo: " + e.getMessage());

        }

        return null;
    }
}
