package JoaoPedroR;
import java.util.Scanner;

public class Jpr37 {

    public static void main(String[] args) {

        System.out.println("*********************************************************************");
        System.out.println("*   Aluno: João Pedro Ribeiro Andrade - RA 0024312                  *");
        System.out.println("*   Classe: Jpr37 - Soma até o número ser múltiplo de 10 (DO...WHILE)*");
        System.out.println("*********************************************************************\n");
        System.out.println("Abaixo o restante do código\n");

        Scanner scan = new Scanner(System.in);

        int numero;
        int soma = 0;

        do {
            System.out.print("Digite um número: ");
            numero = scan.nextInt();

            soma += numero;

        } while (numero % 10 != 0);

        System.out.println("\nA soma dos números digitados é: " + soma);
        System.out.println("(O programa encerrou porque o último número é múltiplo de 10)");

        scan.close();
    }
}
