package JoaoPedroR;

import java.util.Scanner;

public class Jpr26 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("*********************************************************************");
		System.out.println("*   Aluno: João Pedro Ribeiro Andrade - RA 0024312                  *");
		System.out.println("*   Classe: JPR26 - Número primo com while                          *");
		System.out.println("*********************************************************************\n");
		System.out.println("Abaixo o restante do código\n");

		Scanner scan = new Scanner(System.in);

		System.out.print("Digite um número: ");
		int n = scan.nextInt();

		boolean primo = true;
		int i = 2;

		if (n <= 1) {
			primo = false;
		} else {
			while (i <= n / 2) {
				if (n % i == 0) {
					primo = false;
					break;
				}
				i++;
			}
		}

		if (primo) {
			System.out.println("O número " + n + " é primo.");
		} else {
			System.out.println("O número " + n + " NÃO é primo.");
		}

		scan.close();
	}

}
