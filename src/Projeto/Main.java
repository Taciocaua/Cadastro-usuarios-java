package Projeto;

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        CadastroService service = new CadastroService();

        int opcao;
        do {
            System.out.println("\n1 - Cadastro do Usuário");
            System.out.println("2 - Listar Usuários");
            System.out.println("3 - Remover Usuário");
            System.out.println("4 - Sair");

            opcao = scanner.nextInt();
            scanner.nextLine(); //Limpar buffer

            switch (opcao) {
                case 1:
                    System.out.print("Nome: ");
                    String nome = scanner.nextLine();

                    System.out.print("Email: ");
                    String email = scanner.nextLine();

                    System.out.print("Idade: ");
                    int idade = scanner.nextInt();
                    scanner.nextLine(); // limpar buffer

                    service.cadastrar(nome, email, idade);
                    break;

                case 2:
                    service.listar();
                    break;

                case 3:
                    service.remover(scanner);
                    break;

                case 4:
                    System.out.println("Encerrado!");

                default:
                    System.out.println("Opção invalida!");
                    break;
            }

        } while (opcao != 4);

        scanner.close();
    }
}