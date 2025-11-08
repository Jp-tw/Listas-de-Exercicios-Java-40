package JoaoPedroR;

import java.util.Scanner;

public class Jpr02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("*********************************************************************");
		System.out.println("*   Aluno: João Pedro Ribeiro Andrade - RA 0024312                  *");
		System.out.println("*   Classe: JPR02 - Verifica se o número é par ou ímpar             *");
		System.out.println("*********************************************************************\n");

		Scanner entrada = new Scanner(System.in);

		System.out.print("Digite um número: ");
		int numero = entrada.nextInt();

		if (numero % 2 == 0) {
			System.out.println("O número é par.");
		} else {
			System.out.println("O número é ímpar.");
		}

		entrada.close();
	}
}
