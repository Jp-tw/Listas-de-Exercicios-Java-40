package JoaoPedroR;
import java.util.Scanner;

public class Jpr36 {

    public static void main(String[] args) {

        System.out.println("*********************************************************************");
        System.out.println("*   Aluno: João Pedro Ribeiro Andrade - RA 0024312                  *");
        System.out.println("*   Classe: JPR36 - Contagem regressiva de 10 até 1 (DO...WHILE)    *");
        System.out.println("*********************************************************************\n");
        System.out.println("Abaixo o restante do código\n");

        Scanner scan = new Scanner(System.in);

        int numero = 10;

        System.out.println("Contagem regressiva de 10 até 1:\n");

        do {
            System.out.println(numero);
            numero--;
        } while (numero >= 1);

        System.out.println("\nFim da contagem!");

        scan.close();
    }
}
