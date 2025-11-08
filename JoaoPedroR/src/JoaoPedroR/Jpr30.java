package JoaoPedroR;

import java.util.Scanner;

public class Jpr30 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("*********************************************************************");
        System.out.println("*   Aluno: João Pedro Ribeiro Andrade - RA 0024312                  *");
        System.out.println("*   Classe: JPR30 - Menu até escolher sair                          *");
        System.out.println("*********************************************************************\n");
        System.out.println("Abaixo o restante do código\n");

        Scanner scan = new Scanner(System.in);

        int opcao = 0;

        while (opcao != 3) {
            System.out.println("\n===== MENU =====");
            System.out.println("1 - Dizer Olá");
            System.out.println("2 - Mostrar Data e Hora");
            System.out.println("3 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scan.nextInt();

            switch (opcao) {
                case 1:
                    System.out.println("\nOlá, usuário! Seja bem-vindo!");
                    break;
                case 2:
                    System.out.println("\nData e hora atual: " + java.time.LocalDateTime.now());
                    break;
                case 3:
                    System.out.println("\nEncerrando o programa... Até logo!");
                    break;
                default:
                    System.out.println("\nOpção inválida! Tente novamente.");
            }
        }

        scan.close();
	}

}
