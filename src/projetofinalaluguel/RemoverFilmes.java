package projetofinalaluguel;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Scanner;

public class RemoverFilmes {

    public static void removerFilme(Scanner read) {
        System.out.println("\n================================");
        System.out.println("         REMOVER FILME");
        System.out.println("================================");

        Path arquivo = Paths.get("filmes.txt");
        if (!Files.exists(arquivo)) {
            System.out.println("\nNenhum filme cadastrado no sistema!");
            return;
        }

        ListaFuncao.listarFilmes();

        System.out.print("\nDigite o codigo do filme que deseja remover: ");
        String codigo = Safely.getLine(read);

        // 1. Localiza o filme primeiro para obter o titulo antes de confirmar
        String linhaEncontrada = CadastrarLocacao.buscarPorColuna("filmes.txt", 0, codigo);
        if (linhaEncontrada == null) {
            System.out.println("\nFilme nao encontrado!");
            System.out.println("\n================================");
            System.out.println("       OPERACAO FINALIZADA");
            System.out.println("================================");
            return;
        }

        String[] dadosFilme = linhaEncontrada.split(";");
        String tituloFilme = dadosFilme.length >= 2 ? dadosFilme[1].trim() : codigo;
        String descricaoItem = tituloFilme + " (Cod: " + codigo.trim() + ")";

        // 2. Pede confirmacao antes de alterar qualquer arquivo
        if (!Confirmacao.confirmarExclusao(read, descricaoItem)) {
            System.out.println("\n================================");
            System.out.println("       OPERACAO FINALIZADA");
            System.out.println("================================");
            return;
        }

        // 3. Reescreve o arquivo excluindo apenas o filme confirmado
        Path temporario = Paths.get("temporario.txt");
        boolean encontrado = false;

        try (BufferedReader br = Files.newBufferedReader(arquivo, StandardCharsets.UTF_8);
             BufferedWriter bw = Files.newBufferedWriter(temporario, StandardCharsets.UTF_8)) {

            String linha;
            while ((linha = br.readLine()) != null) {
                if (linha.trim().isEmpty()) {
                    continue;
                }
                String[] dados = linha.split(";");
                if (dados.length > 0 && dados[0].trim().equalsIgnoreCase(codigo.trim())) {
                    encontrado = true;
                } else {
                    bw.write(linha);
                    bw.newLine();
                }
            }
        } catch (IOException e) {
            System.out.println("\nErro ao acessar o arquivo: " + e.getMessage());
            return;
        }

        try {
            if (encontrado) {
                Files.move(temporario, arquivo, StandardCopyOption.REPLACE_EXISTING);
                System.out.println("\nFilme removido com sucesso!");
            } else {
                Files.deleteIfExists(temporario);
                System.out.println("\nFilme nao encontrado!");
            }
        } catch (IOException e) {
            System.out.println("\nErro ao atualizar o arquivo: " + e.getMessage());
        }

        System.out.println("\n================================");
        System.out.println("       OPERACAO FINALIZADA");
        System.out.println("================================");
    }
}