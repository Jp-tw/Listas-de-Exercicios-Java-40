package JoaoPedroR;

import java.util.Scanner;

public class Jpr17 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("*********************************************************************");
        System.out.println("*   Aluno: João Pedro Ribeiro Andrade - RA 0024312                  *");
        System.out.println("*   Classe: JPR17 - Quadrado dos números de 1 a 10                  *");
        System.out.println("*********************************************************************\n");
        System.out.println("Abaixo o restante do código\n");

        Scanner scan = new Scanner(System.in);

        System.out.println("Quadrado dos números de 1 a 10:\n");

        for (int i = 1; i <= 10; i++) {
            int quadrado = i * i;
            System.out.println(i + "² = " + quadrado);
        }

        scan.close();
	}

}
