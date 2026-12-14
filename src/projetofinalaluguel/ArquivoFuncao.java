package projetofinalaluguel;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public static void inicializarArquivos() {
    String[] arquivos = {"clientes.txt", "filmes.txt", "locacoes.txt", "credenciais.txt"};

    for (String nomeArquivo : arquivos) {
        File arquivo = new File(nomeArquivo);
        try {
            if (!arquivo.exists()) {
                arquivo.createNewFile();
                // Se criou o credenciais.txt do zero, adiciona um usuário padrão
                if (nomeArquivo.equals("credenciais.txt")) {
                    try (FileWriter writer = new FileWriter(arquivo)) {
                        writer.write("admin;1234\n"); // Ajuste o separador (; ou ,) conforme o seu padrão atual
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Erro ao inicializar o arquivo " + nomeArquivo + ": " + e.getMessage());
        }
    }
}

public class ArquivoFuncao {

    // Adicionar informações ao arquivo
    public static void adicionar(String arquivo, String dados) {

        try (BufferedWriter bw = new BufferedWriter(
                new FileWriter(arquivo, true))) {

            bw.write(dados);
            bw.newLine();

            System.out.println("Dados salvos com sucesso!");

        } catch (IOException e) {
            System.out.println("Erro ao salvar: " + e.getMessage());
        }
    }

    // Ler informações do arquivo
    public static void listar(String arquivo) {

        try (BufferedReader br = new BufferedReader(
                new FileReader(arquivo))) {

            String linha;

            while ((linha = br.readLine()) != null) {
                System.out.println(linha);
            }

        } catch (IOException e) {
            System.out.println("Erro ao ler arquivo: " + e.getMessage());
        }
    }
}
