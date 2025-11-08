package JoaoPedroR;
import java.util.Scanner;

public class Jpr31 {

    public static void main(String[] args) {

        System.out.println("*********************************************************************");
        System.out.println("*   Aluno: João Pedro Ribeiro Andrade - RA 0024312                  *");
        System.out.println("*   Classe: JPR31 - Contar de 1 a 10 com DO...WHILE                 *");
        System.out.println("*********************************************************************\n");
        System.out.println("Abaixo o restante do código\n");

        Scanner scan = new Scanner(System.in);

        int i = 1;

        System.out.println("Contando de 1 a 10:\n");

        do {
            System.out.println(i);
            i++;
        } while (i <= 10);

        System.out.println("\nFim da contagem!");

        scan.close();
    }
}
