package JoaoPedroR;

import java.util.Scanner;

public class Jpr15 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("*********************************************************************");
		System.out.println("*   Aluno: João Pedro Ribeiro Andrade - RA 0024312                  *");
		System.out.println("*   Classe: JPR15 - Fatorial de um número                           *");
		System.out.println("*********************************************************************\n");
		System.out.println("Abaixo o restante do código\n");

		Scanner scan = new Scanner(System.in);

		System.out.print("Digite um número para calcular o fatorial: ");
		int n = scan.nextInt();

		int fatorial = 1;

		for (int i = 1; i <= n; i++) {
			fatorial *= i;
		}

		System.out.println("O fatorial de " + n + " é: " + fatorial);

		scan.close();

	}

}
