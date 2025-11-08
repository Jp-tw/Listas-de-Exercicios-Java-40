package JoaoPedroR;

import java.util.Scanner;

public class Jpr16 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

        System.out.println("*********************************************************************");
        System.out.println("*   Aluno: João Pedro Ribeiro Andrade - RA 0024312                  *");
        System.out.println("*   Classe: JPR16 - Contagem regressiva                             *");
        System.out.println("*********************************************************************\n");
        System.out.println("Abaixo o restante do código\n");

        Scanner scan = new Scanner(System.in);

        System.out.println("Contagem regressiva de 10 até 1:\n");

        for (int i = 10; i >= 1; i--) {
            System.out.println(i);
        }

        System.out.println("\nFim da contagem!");

        scan.close();
	}

}
