package projetofinalaluguel;

import java.util.Scanner;

public class Clientes {

    String codigo;
    String nome;
    String cpf;
    int idade;
    String telefone;
    String email;

    void exibirCliente() {
        System.out.printf("\n/--------------- FICHA DO CLIENTE ---------------\\ \n\n");
        System.out.printf("Codigo: %s\n", codigo);
        System.out.printf("Nome: %s\n", nome);
        System.out.printf("CPF: %s\n", cpf);
        System.out.printf("Idade: %d\n", idade);
        System.out.printf("Telefone: %s\n", telefone);
        System.out.printf("Email: %s\n", email);
    }

    void cadastrarCliente(Scanner read) {
        System.out.print("Informe o codigo do cliente: ");
        codigo = Safely.getLine(read);
        System.out.print("Informe o nome do cliente: ");
        nome = Safely.getLine(read);
        System.out.print("Informe o CPF do cliente: ");
        cpf = Safely.getLine(read);
        System.out.print("Informe a idade do cliente: ");
        idade = Safely.getInt(read);
        System.out.print("Informe o telefone do cliente: ");
        telefone = Safely.getLine(read);
        System.out.print("Informe o email do cliente: ");
        email = Safely.getLine(read);
    }
}