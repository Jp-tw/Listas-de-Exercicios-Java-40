package JoaoPedroR;

import java.util.Scanner;

public class Jpr14 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	     System.out.println("*********************************************************************");
	        System.out.println("*   Aluno: João Pedro Ribeiro Andrade - RA 0024312                  *");
	        System.out.println("*   Classe: JPR14 - Números pares de 0 a 50                         *");
	        System.out.println("*********************************************************************\n");
	        System.out.println("Abaixo o restante do código\n");

	        Scanner scan = new Scanner(System.in);

	        System.out.println("Números pares de 0 a 50:\n");

	        for (int i = 0; i <= 50; i++) {
	            if (i % 2 == 0) {
	                System.out.println(i);
	            }
	        }

	        scan.close();
	}

}
