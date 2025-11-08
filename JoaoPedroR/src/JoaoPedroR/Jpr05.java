package JoaoPedroR;

import java.util.Scanner;

public class Jpr05 {

	public static void main(String[] args) {

		System.out.println("*********************************************************************");
		System.out.println("*   Aluno: João Pedro Ribeiro Andrade - RA 0024312                  *");
		System.out.println("*   Classe: JPR05 - Notas e aprovação                               *");
		System.out.println("*********************************************************************\n");

		Scanner scan = new Scanner(System.in);

		System.out.print("Digite a primeira nota: ");
		double n1 = scan.nextDouble();

		System.out.print("Digite a segunda nota: ");
		double n2 = scan.nextDouble();

		double media = (n1 + n2) / 2;

		System.out.println("\nMédia final: " + media);

		if (media >= 7.0) {
			System.out.println("Aluno aprovado!");
		} else if (media >= 5.0) {
			System.out.println("Aluno em recuperação.");
		} else {
			System.out.println("Aluno reprovado.");
		}

		scan.close();
	}
}