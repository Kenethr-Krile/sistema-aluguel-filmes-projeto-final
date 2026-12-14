package projetofinalaluguel;

import java.io.*;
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

        System.out.print("Digite o codigo do filme que deseja remover: ");
        String codigo = Safely.getLine(read);

        Path arquivo = Paths.get("filmes.txt");
        Path temporario = Paths.get("temporario.txt");
        boolean encontrado = false;

        try (BufferedReader br = Files.newBufferedReader(arquivo, StandardCharsets.UTF_8);
             BufferedWriter bw = Files.newBufferedWriter(temporario, StandardCharsets.UTF_8)) {

            String linha;
            while ((linha = br.readLine()) != null) {
                if (linha.startsWith(codigo + ";")) {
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
