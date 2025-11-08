package JoaoPedroR;

import java.util.Scanner;

public class Jpr07 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("*********************************************************************");
		System.out.println("*   Aluno: João Pedro Ribeiro Andrade - RA 0024312                  *");
		System.out.println("*   Classe: JPR07 - Triângulo válido                                *");
		System.out.println("*********************************************************************\n");
		System.out.println("Abaixo o restante do código\n");

		Scanner scan = new Scanner(System.in);

		System.out.print("Digite o valor do primeiro lado: ");
		double lado1 = scan.nextDouble();

		System.out.print("Digite o valor do segundo lado: ");
		double lado2 = scan.nextDouble();

		System.out.print("Digite o valor do terceiro lado: ");
		double lado3 = scan.nextDouble();

		if (lado1 + lado2 > lado3 && lado1 + lado3 > lado2 && lado2 + lado3 > lado1) {
			System.out.println("Os lados formam um triângulo válido!");
		} else {
			System.out.println("Os lados NÃO formam um triângulo válido.");
		}

		scan.close();
	}
}