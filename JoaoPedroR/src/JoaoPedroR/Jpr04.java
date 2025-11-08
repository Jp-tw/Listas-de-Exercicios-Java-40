package JoaoPedroR;

import java.util.Scanner;

public class Jpr04 {

	public static void main(String[] args) {

		System.out.println("*********************************************************************");
		System.out.println("*   Aluno: João Pedro Ribeiro Andrade - RA 0024312                  *");
		System.out.println("*   Classe: JPR04 - Pode votar?                                     *");
		System.out.println("*********************************************************************\n");

		Scanner entrada = new Scanner(System.in);

		System.out.print("Digite sua idade: ");
		int idade = entrada.nextInt();

		if (idade < 16) {
			System.out.println("Você ainda NÃO pode votar.");
		} else if ((idade >= 16 && idade < 18) || idade > 70) {
			System.out.println("Seu voto é OPCIONAL.");
		} else {
			System.out.println("Seu voto é OBRIGATÓRIO.");
		}

		entrada.close();
	}
}
