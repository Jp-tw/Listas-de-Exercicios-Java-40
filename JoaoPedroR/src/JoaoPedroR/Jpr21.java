package JoaoPedroR;

import java.util.Scanner;

public class Jpr21 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("*********************************************************************");
        System.out.println("*   Aluno: João Pedro Ribeiro Andrade - RA 0024312                  *");
        System.out.println("*   Classe: JPR21 - Contar até 10 com while                         *");
        System.out.println("*********************************************************************\n");
        System.out.println("Abaixo o restante do código\n");

        Scanner scan = new Scanner(System.in);

        int i = 1;

        System.out.println("Contando de 1 até 10:\n");

        while (i <= 10) {
            System.out.println(i);
            i++;
        }

        System.out.println("\nFim da contagem!");

        scan.close();
	}

}
