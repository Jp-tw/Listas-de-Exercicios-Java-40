package JoaoPedroR;

import java.util.Scanner;

public class Jpr13 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	    System.out.println("*********************************************************************");
        System.out.println("*   Aluno: João Pedro Ribeiro Andrade - RA 0024312                  *");
        System.out.println("*   Classe: JPR13 - Soma dos 100 primeiros números naturais         *");
        System.out.println("*********************************************************************\n");
        System.out.println("Abaixo o restante do código\n");

        Scanner scan = new Scanner(System.in);

        int soma = 0;

        for (int i = 1; i <= 100; i++) {
            soma += i;
        }

        System.out.println("A soma dos 100 primeiros números naturais é: " + soma);

        scan.close();
		
	}

}
