package JoaoPedroR;

import java.util.Scanner;

public class Jpr22 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("*********************************************************************");
        System.out.println("*   Aluno: João Pedro Ribeiro Andrade - RA 0024312                  *");
        System.out.println("*   Classe: JPR22 - Soma de números até digitar zero                *");
        System.out.println("*********************************************************************\n");
        System.out.println("Abaixo o restante do código\n");

        Scanner scan = new Scanner(System.in);

        int numero;
        int soma = 0;

        System.out.println("Digite números para somar (digite 0 para encerrar):\n");

        System.out.print("Digite um número: ");
        numero = scan.nextInt();

        while (numero != 0) {
            soma += numero;

            System.out.print("Digite outro número (0 para sair): ");
            numero = scan.nextInt();
        }

        System.out.println("\nA soma total dos números digitados é: " + soma);

        scan.close();
	}

}
