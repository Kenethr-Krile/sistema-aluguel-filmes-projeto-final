package projetofinalaluguel;

import java.util.Scanner;

public class MenuInterativo{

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

        String loginRegistrado = "admin";
        String senhaRegistrada = "1234";

        int tentativas = 3;

        while (tentativas > 0) {

            System.out.println("\n===== LOGIN =====");

            System.out.print("Login: ");
            String login = read.nextLine();

            System.out.print("Senha: ");
            String senha = read.nextLine();

            if (login.equals(loginRegistrado)
                    && senha.equals(senhaRegistrada)) {

                System.out.println("\nLogin realizado com sucesso!");
                return true;

            } else {

                tentativas--;

                System.out.println("\nLogin ou senha incorretos.");

                if (tentativas > 0) {
                    System.out.println(
                            "Tentativas restantes: " + tentativas
                    );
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
            System.out.println("6 - Simular locação");
            System.out.println("7 - Cadastrar locação");
            System.out.println("8 - Buscar locação por filme");
            System.out.println("9 - Buscar locação por cliente");
            System.out.println("10 - Listar todas as locações");
            System.out.println("11 - Listar locações por período");
            System.out.println("0 - Sair");
            System.out.println("==============================");

            System.out.print("Escolha uma opção: ");

            // Validação da entrada
            while (!read.hasNextInt()) {

                System.out.println(
                        "Opção inválida. Digite apenas números."
                );

                read.next();
                System.out.print("Escolha uma opção: ");
            }

            escolha = read.nextInt();

            switch (escolha) {

                case 1:
                    System.out.println(
                            "\n[ Cadastrar filme ]"
                    );
                    // Chamar função de cadastrar filme
                    break;

                case 2:
                    System.out.println(
                            "\n[ Remover filme ]"
                    );
                    // Chamar função de remover filme
                    break;

                case 3:
                    System.out.println(
                            "\n[ Listar filmes ]"
                    );
                    // Chamar função de listar filmes
                    break;

                case 4:
                    System.out.println(
                            "\n[ Cadastrar cliente ]"
                    );
                    // Chamar função de cadastrar cliente
                    break;

                case 5:
                    System.out.println(
                            "\n[ Listar clientes ]"
                    );
                    // Chamar função de listar clientes
                    break;

                case 6:
                    System.out.println(
                            "\n[ Simular locação ]"
                    );
                    // Chamar função de simular locação
                    break;

                case 7:
                    System.out.println(
                            "\n[ Cadastrar locação ]"
                    );
                    // Chamar função de cadastrar locação
                    break;

                case 8:
                    System.out.println(
                            "\n[ Buscar locação por filme ]"
                    );
                    // Chamar função de busca por filme
                    break;

                case 9:
                    System.out.println(
                            "\n[ Buscar locação por cliente ]"
                    );
                    // Chamar função de busca por cliente
                    break;

                case 10:
                    System.out.println(
                            "\n[ Listar todas as locações ]"
                    );
                    // Chamar função de listar todas as locações
                    break;

                case 11:
                    System.out.println(
                            "\n[ Locações por período ]"
                    );
                    // Chamar função de relatório por período
                    break;

                case 0:
                    System.out.println(
                            "\nEncerrando o sistema..."
                    );
                    break;

                default:
                    System.out.println(
                            "\nOpção inválida."
                    );
            }

        } while (escolha != 0);
    }
}
