package JoaoPedroR;

import java.util.Scanner;

public class Jpr12 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 System.out.println("*********************************************************************");
	        System.out.println("*   Aluno: João Pedro Ribeiro Andrade - RA 0024312                  *");
	        System.out.println("*   Classe: JPR12 - Tabuada de um número                            *");
	        System.out.println("*********************************************************************\n");
	        System.out.println("Abaixo o restante do código\n");

	        Scanner scan = new Scanner(System.in);

	        System.out.print("Digite um número para ver sua tabuada: ");
	        int n = scan.nextInt();

	        System.out.println("\nTabuada do número " + n + ":\n");

	        for (int i = 1; i <= 10; i++) {
	            System.out.println(n + " x " + i + " = " + (n * i));
	        }

	        scan.close();
		
	}

}
