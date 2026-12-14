package projetofinalaluguel;

import java.io.BufferedWriter;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class CadastrarFilmes {

    private static final String CAMINHO_ARQUIVO = "filmes.txt";

    public static void cadastrarESalvar(Scanner read) {
        Filmes filme = new Filmes();
        filme.cadastrarFicha(read);
        salvarNoArquivo(filme);
    }

    public static void salvarNoArquivo(Filmes filme) {
        try (BufferedWriter writer = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(CAMINHO_ARQUIVO, true), StandardCharsets.UTF_8))) {

            String linha = String.format(Locale.US, "%s;%s;%d;%d;%d;%s;%.2f;%.1f",
                    filme.codigo,
                    filme.titulo,
                    filme.anoLancamento,
                    filme.classificacaoIdade,
                    filme.duracao,
                    filme.genero,
                    filme.preco,
                    filme.nota
            );

            writer.write(linha);
            writer.newLine();
            System.out.println("Filme salvo com sucesso em " + CAMINHO_ARQUIVO + "!");

        } catch (IOException e) {
            System.out.println("Erro ao salvar o filme no arquivo: " + e.getMessage());
        }
    }
}