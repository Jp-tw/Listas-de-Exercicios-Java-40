package JoaoPedroR;
import java.util.Scanner;

public class Jpr32 {

    public static void main(String[] args) {

        System.out.println("*********************************************************************");
        System.out.println("*   Aluno: João Pedro Ribeiro Andrade - RA 0024312                  *");
        System.out.println("*   Classe: JPR32 - Tabuada de um número com - DO - WHILE           *");
        System.out.println("*********************************************************************\n");
        System.out.println("Abaixo o restante do código\n");

        Scanner scan = new Scanner(System.in);

        System.out.print("Digite um número para ver sua tabuada: ");
        int n = scan.nextInt();

        int i = 1;

        System.out.println("\nTabuada do número " + n + ":\n");

        do {
            System.out.println(n + " x " + i + " = " + (n * i));
            i++;
        } while (i <= 10);

        System.out.println("\nFim da tabuada!");

        scan.close();
    }
}
