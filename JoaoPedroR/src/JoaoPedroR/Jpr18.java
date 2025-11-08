package JoaoPedroR;

import java.util.Scanner;

public class Jpr18 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("*********************************************************************");
        System.out.println("*   Aluno: João Pedro Ribeiro Andrade - RA 0024312                  *");
        System.out.println("*   Classe: JPR18 - Múltiplos de 3 entre 1 e 30                     *");
        System.out.println("*********************************************************************\n");
        System.out.println("Abaixo o restante do código\n");

        Scanner scan = new Scanner(System.in);

        System.out.println("Múltiplos de 3 entre 1 e 30:\n");

        for (int i = 1; i <= 30; i++) {
            if (i % 3 == 0) {
                System.out.println(i);
            }
        }

        scan.close();
	}

}
