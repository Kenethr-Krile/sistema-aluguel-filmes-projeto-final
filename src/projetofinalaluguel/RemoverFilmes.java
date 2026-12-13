

package projetofinalaluguel;

import java.util.Scanner;
import java.io.*;

public class RemoverFilmes {

    public static void main(String[] args) {

        Scanner read = new Scanner(System.in);

        System.out.println("\n================================");
        System.out.println("         REMOVER FILME");
        System.out.println("================================");

        System.out.print("Digite o codigo do filme que deseja remover: ");
        String codigo = read.nextLine();

        String arquivo = "filmes.txt";
        String temporario = "temporario.txt";

        boolean encontrado = false;

        try {

            BufferedReader br = new BufferedReader(
                new FileReader(arquivo));

            BufferedWriter bw = new BufferedWriter(
                new FileWriter(temporario));

            String linha;

            while ((linha = br.readLine()) != null) {

                if (linha.startsWith(codigo + ";")) {

                    encontrado = true;

                } else {

                    bw.write(linha);
                    bw.newLine();

                }
            }

            br.close();
            bw.close();

            File original = new File(arquivo);
            File novo = new File(temporario);

            if (encontrado) {

                if (original.delete()) {

                    if (novo.renameTo(original)) {
                        System.out.println("\nFilme removido com sucesso!");
                    } else {
                        System.out.println("\nErro ao atualizar o arquivo!");
                    }

                } else {
                    System.out.println("\nErro ao remover o filme!");
                }

            } else {

                novo.delete();

                System.out.println("\nFilme nao encontrado!");
            }

        } catch (IOException e) {

            System.out.println("\nErro ao acessar o arquivo: " + e.getMessage());

        }

        System.out.println("\n================================");
        System.out.println("       OPERACAO FINALIZADA");
        System.out.println("================================");

    }
}
