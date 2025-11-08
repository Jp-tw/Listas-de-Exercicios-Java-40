package JoaoPedroR;

public class Jpr01 {

	public static void main(String[] args) {

		// TODO Auto-generated method stub

		System.out.println("*********************************************************************");
		System.out.println("*   Aluno: João Pedro Ribeiro Andrade - RA 0024312                  *");
		System.out.println("*   Programa: JPR01 - Verifica se o número é positivo ou negativo   *");
		System.out.println("*********************************************************************");

		System.out.println("Abaixo o restante do código\n");
		java.util.Scanner entrada = new java.util.Scanner(System.in);

		System.out.print("Digite um número: ");
		int numero = entrada.nextInt();

		if (numero > 0) {
			System.out.println("O número é positivo.");
		} else if (numero < 0) {
			System.out.println("O número é negativo.");
		} else {
			System.out.println("O número é zero.");
		}

		entrada.close();
	}

}
