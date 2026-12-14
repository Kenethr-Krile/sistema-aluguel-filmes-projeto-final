package projetofinalaluguel;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Scanner;

public class MenuInterativo {

    public static void main(String[] args) {

        Scanner read = new Scanner(System.in);

        if (login(read)) {
            menuInterativo(read);
        }

        read.close();
    }

    // =========================
    // LOGIN
    // =========================

    public static boolean login(Scanner read) {
        Path arquivoCredenciais = Paths.get("credenciais.txt");

        String loginRegistrado = null;
        String senhaRegistrada = null;

        try {
            if (!Files.exists(arquivoCredenciais)) {
                System.out.println("\nArquivo de credenciais não encontrado: " + arquivoCredenciais.toAbsolutePath());
                return false;
            }

            List<String> linhas = Files.readAllLines(arquivoCredenciais);
            for (String linha : linhas) {
                String limpa = linha.trim();
                if (limpa.isEmpty() || limpa.startsWith("#")) {
                    continue; // Ignora linhas vazias ou comentários
                }

                String[] partes = limpa.split(":", 2);
                if (partes.length == 2) {
                    loginRegistrado = partes[0].trim();
                    senhaRegistrada = partes[1].trim();
                    break;
                }
            }
        } catch (IOException e) {
            System.out.println("\nErro ao ler o arquivo de credenciais: " + e.getMessage());
            return false;
        }

        if (loginRegistrado == null || senhaRegistrada == null) {
            System.out.println("\nFormato inválido no arquivo de credenciais. Use login:senha");
            return false;
        }

        int tentativas = 3;

        while (tentativas > 0) {
            System.out.println("\n===== LOGIN =====");

            System.out.print("Login: ");
            String login = read.nextLine();

            System.out.print("Senha: ");
            String senha = read.nextLine();

            if (login.equals(loginRegistrado) && senha.equals(senhaRegistrada)) {
                System.out.println("\nLogin realizado com sucesso!");
                return true;
            } else {
                tentativas--;

                System.out.println("\nLogin ou senha incorretos.");

                if (tentativas > 0) {
                    System.out.println("Tentativas restantes: " + tentativas);
                }
            }
        }

        System.out.println("\nNúmero máximo de tentativas atingido.");

        return false;
    }

    // =========================
    // MENU INTERATIVO
    // =========================

    public static void menuInterativo(Scanner read) {

        int escolha;

        do {

            System.out.println("\n==============================");
            System.out.println("       MENU DA LOCADORA");
            System.out.println("==============================");
            System.out.println("1 - Cadastrar filme");
            System.out.println("2 - Remover filme");
            System.out.println("3 - Listar filmes");
            System.out.println("4 - Cadastrar cliente");
            System.out.println("5 - Listar clientes");
            System.out.println("6 - Simular locacao");
            System.out.println("7 - Cadastrar locacao");
            System.out.println("8 - Buscar locacao por filme");
            System.out.println("9 - Buscar locacao por cliente");
            System.out.println("10 - Listar todas as locacoes");
            System.out.println("11 - Listar locacoes por periodo");
            System.out.println("12 - Devolver locacao");
            System.out.println("0 - Sair");
            System.out.println("==============================");

            System.out.print("Escolha uma opcao: ");

            // Validação da entrada
            while (!read.hasNextInt()) {
                System.out.println("Opcao invalida. Digite apenas numeros.");
                read.next();
                System.out.print("Escolha uma opcao: ");
            }

            escolha = read.nextInt();
            read.nextLine(); // Consome a quebra de linha pendente

            switch (escolha) {

                case 1:
                    System.out.println("\n[ Cadastrar filme ]");
                    CadastrarFilmes.cadastrarESalvar(read);
                    
                    break;

                case 2:
                    System.out.println("\n[ Remover filme ]");
                    RemoverFilmes.removerFilme(read);
                    break;

                case 3:
                    System.out.println("\n[ Listar filmes ]");
                    ListaFuncao.listarFilmes();
                    break;

                case 4:
                    System.out.println("\n[ Cadastrar cliente ]");
                    CadastrarClientes.cadastrarESalvar(read);
                    break;

                case 5:
                    System.out.println("\n[ Listar clientes ]");
                    ListaFuncao.listarClientes();
                    break;

                case 6:
                    System.out.println("\n[ Simular locação ]");
                    CadastrarLocacao.simularLocacao(read);
                    break;

                case 7:
                    System.out.println("\n[ Cadastrar locação ]");
                    CadastrarLocacao.cadastroLocacao(read);
                    break;

                case 8:
                    System.out.println("\n[ Buscar locação por filme ]");
                    ListaFuncao.listarLocacaoPorFilme(read);
                    break;

                case 9:
                    System.out.println("\n[ Buscar locação por cliente ]");
                    ListaFuncao.listarLocacaoPorCliente(read);
                    break;

                case 10:
                    System.out.println("\n[ Listar todas as locações ]");
                    ListaFuncao.listarLocacao(read);
                    break;

                case 11:
                    System.out.println("\n[ Locações por periodo ]");
                    ListaFuncao.listarLocacaoPorPeriodo(read);
                    break;
                case 12:
                    System.out.println("\n [ Devolver Locacao ]");
                    DevolverLocacao.devolverFilme(read);
                    break;

                case 0:
                    System.out.println("\nEncerrando o sistema...");
                    break;

                default:
                    System.out.println("\nOpção invalida.");
            }

        } while (escolha != 0);
    }
}