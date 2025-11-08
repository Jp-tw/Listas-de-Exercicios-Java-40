package JoaoPedroR;
import java.util.Scanner;

public class Jpr38 {

    public static void main(String[] args) {

        System.out.println("*********************************************************************");
        System.out.println("*   Aluno: João Pedro Ribeiro Andrade - RA 0024312                  *");
        System.out.println("*   Classe: JPR38 - Confirmar saída com 's' (DO...WHILE)            *");
        System.out.println("*********************************************************************\n");
        System.out.println("Abaixo o restante do código\n");

        Scanner scan = new Scanner(System.in);
        char resposta;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1 - Opção 1");
            System.out.println("2 - Opção 2");
            System.out.println("s - Sair");
            System.out.print("Escolha uma opção: ");
            resposta = scan.next().toLowerCase().charAt(0);

            if (resposta == '1') {
                System.out.println("\nVocê escolheu a Opção 1!");
            } else if (resposta == '2') {
                System.out.println("\nVocê escolheu a Opção 2!");
            } else if (resposta != 's') {
                System.out.println("\nOpção inválida! Tente novamente.");
            }

        } while (resposta != 's');

        System.out.println("\nPrograma encerrado. Até logo!");

        scan.close();
    }
}
