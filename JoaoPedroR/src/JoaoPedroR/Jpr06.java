package JoaoPedroR;

import java.util.Scanner;

public class Jpr06 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("*********************************************************************");
		System.out.println("*   Aluno: João Pedro Ribeiro Andrade - RA 0024312                  *");
		System.out.println("*   Classe: JPR06 - Múltiplo de 3 e/ou 5                            *");
		System.out.println("*********************************************************************\n");

		Scanner scan = new Scanner(System.in);

		System.out.print("Digite um número: ");
		int n = scan.nextInt();

		if (n % 3 == 0 && n % 5 == 0) {
			System.out.println("O número é múltiplo de 3 e de 5.");
		} else if (n % 3 == 0) {
			System.out.println("O número é múltiplo de 3.");
		} else if (n % 5 == 0) {
			System.out.println("O número é múltiplo de 5.");
		} else {
			System.out.println("O número não é múltiplo de 3 nem de 5.");
		}

		scan.close();
	}
}