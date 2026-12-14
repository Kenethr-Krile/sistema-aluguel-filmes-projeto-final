package projetofinalaluguel;

import java.io.BufferedWriter;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class CadastrarClientes {

    private static final String CAMINHO_ARQUIVO = "clientes.txt";

    public static void cadastrarESalvar(Scanner read) {
        Clientes cliente = new Clientes();
        cliente.cadastrarCliente(read);
        salvarNoArquivo(cliente);
    }

    public static void salvarNoArquivo(Clientes cliente) {
        try (BufferedWriter writer = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(CAMINHO_ARQUIVO, true), StandardCharsets.UTF_8))) {

            // Padrao: codigo;nome;cpf;idade;telefone;email
            String linha = String.format("%s;%s;%s;%d;%s;%s",
                    cliente.codigo,
                    cliente.nome,
                    cliente.cpf,
                    cliente.idade,
                    cliente.telefone,
                    cliente.email
            );

            writer.write(linha);
            writer.newLine();
            System.out.println("Cliente salvo com sucesso em " + CAMINHO_ARQUIVO + "!");

        } catch (IOException e) {
            System.out.println("Erro ao salvar o cliente no arquivo: " + e.getMessage());
        }
    }
}