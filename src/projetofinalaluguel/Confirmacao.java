
package projetofinalaluguel;

import java.util.Scanner;

public class Confirmacao {

    public static boolean confirmarExclusao(Scanner read, String item) {

        System.out.println("\n====================================");
        System.out.println("         CONFIRMAR EXCLUSAO");
        System.out.println("====================================");

        System.out.println("Tem certeza que deseja excluir: " + item + "?");
        System.out.println("------------------------------------");
        System.out.println("1 - Sim, desejo excluir");
        System.out.println("2 - Nao, cancelar exclusao");
        System.out.print("Escolha uma opcao: ");

        String opcao = Safely.getLine(read);

        if (opcao.equals("1")) {
            System.out.println("\nExclusao confirmada!");
            return true;

        } else if (opcao.equals("2")) {
            System.out.println("\nExclusao cancelada!");
            return false;

        } else {
            System.out.println("\nOpcao invalida. Exclusao cancelada!");
            return false;
        }
    }

    public static boolean confirmarAcao(Scanner read, String titulo, String pergunta) {

        System.out.println("\n====================================");
        System.out.println("         " + titulo);
        System.out.println("====================================");

        System.out.println(pergunta);
        System.out.println("------------------------------------");
        System.out.println("1 - Sim, confirmar");
        System.out.println("2 - Nao, cancelar");
        System.out.print("Escolha uma opcao: ");

        String opcao = Safely.getLine(read);

        if (opcao.equals("1")) {
            System.out.println("\nOperacao confirmada!");
            return true;

        } else if (opcao.equals("2")) {
            System.out.println("\nOperacao cancelada!");
            return false;

        } else {
            System.out.println("\nOpcao invalida. Operacao cancelada!");
            return false;
        }
    }
}
