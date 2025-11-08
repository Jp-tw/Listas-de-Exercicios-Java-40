package JoaoPedroR;
import java.util.Scanner;

public class Jpr33 {

    public static void main(String[] args) {

        System.out.println("*********************************************************************");
        System.out.println("*   Aluno: João Pedro Ribeiro Andrade - RA 0024312                  *");
        System.out.println("*   Classe: JPR33 - Menu com opção de sair (DO - WHILE)             *");
        System.out.println("*********************************************************************\n");
        System.out.println("Abaixo o restante do código\n");

        Scanner scan = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1 - Mensagem");
            System.out.println("2 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scan.nextInt();

            if (opcao == 1) {
                System.out.println("\nVocê escolheu a mensagem!");
            } else if (opcao != 2) {
                System.out.println("\nOpção inválida! Tente novamente.");
            }

        } while (opcao != 2);

        System.out.println("\nPrograma encerrado. Até logo!");

        scan.close();
    }
}
