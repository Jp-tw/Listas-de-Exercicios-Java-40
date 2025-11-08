package JoaoPedroR;

import java.util.Scanner;

public class Jpr20 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("*********************************************************************");
        System.out.println("*   Aluno: João Pedro Ribeiro Andrade - RA 0024312                  *");
        System.out.println("*   Classe: JPR20 - Números de Fibonacci (n termos)                 *");
        System.out.println("*********************************************************************\n");
        System.out.println("Abaixo o restante do código\n");

        Scanner scan = new Scanner(System.in);

        System.out.print("Digite a quantidade de termos da sequência de Fibonacci: ");
        int n = scan.nextInt();

        int a = 0, b = 1;

        System.out.println("\nSequência de Fibonacci com " + n + " termos:\n");

        for (int i = 1; i <= n; i++) {
            System.out.print(a + " ");
            int proximo = a + b;
            a = b;
            b = proximo;
        }

        System.out.println("\n\nFim da sequência!");

        scan.close();
	}

}
