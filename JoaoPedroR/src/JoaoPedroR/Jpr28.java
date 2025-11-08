package JoaoPedroR;

import java.util.Scanner;

public class Jpr28 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("*********************************************************************");
        System.out.println("*   Aluno: João Pedro Ribeiro Andrade - RA 0024312                  *");
        System.out.println("*   Classe: JPR28 - Soma dos pares entre 1 e 100                    *");
        System.out.println("*********************************************************************\n");
        System.out.println("Abaixo o restante do código\n");

        Scanner scan = new Scanner(System.in);

        int numero = 1;
        int soma = 0;

        while (numero <= 100) {
            if (numero % 2 == 0) {
                soma += numero;
            }
            numero++;
        }

        System.out.println("A soma dos números pares entre 1 e 100 é: " + soma);

        scan.close();
		
	}

}
