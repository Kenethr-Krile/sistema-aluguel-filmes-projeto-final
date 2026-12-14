
package projetofinalaluguel;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Locale;

public class CadastrarFilmes {

    private static final String CAMINHO_ARQUIVO = "filmes.txt";

    // Método para cadastrar pelo console e já salvar no filmes.txt
    public static void cadastrarESalvar() {
        Filmes filme = new Filmes();
        filme.cadastrarFicha();
        salvarNoArquivo(filme);
    }

    // Método para gravar um objeto Filmes no arquivo filmes.txt
    public static void salvarNoArquivo(Filmes filme) {
        // O parâmetro 'true' no FileWriter garante que o novo filme seja adicionado ao final do arquivo
        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter(CAMINHO_ARQUIVO, StandardCharsets.UTF_8, true))) {

            // Locale.US garante que nota e preco sejam gravados com ponto (ex: 15.50)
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