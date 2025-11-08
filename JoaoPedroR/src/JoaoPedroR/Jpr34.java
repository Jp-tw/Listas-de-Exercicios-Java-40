package JoaoPedroR;
import java.util.Scanner;

public class Jpr34 {

    public static void main(String[] args) {

        System.out.println("*********************************************************************");
        System.out.println("*   Aluno: João Pedro Ribeiro Andrade - RA 0024312                  *");
        System.out.println("*   Classe: JPR34 - Pedir senha até acertar (DO...WHILE)            *");
        System.out.println("*********************************************************************\n");
        System.out.println("Abaixo o restante do código\n");

        Scanner scan = new Scanner(System.in);

        final int senhaCorreta = 1111;
        int senhaDigitada;

        do {
            System.out.print("Digite a senha: ");
            senhaDigitada = scan.nextInt();

            if (senhaDigitada != senhaCorreta) {
                System.out.println("Senha incorreta! Tente novamente.\n");
            }

        } while (senhaDigitada != senhaCorreta);

        System.out.println("\nAcesso liberado!");

        scan.close();
    }
}
