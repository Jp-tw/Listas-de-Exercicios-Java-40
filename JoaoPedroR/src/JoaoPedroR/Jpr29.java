package JoaoPedroR;

import java.util.Scanner;

public class Jpr29 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	
		System.out.println("*********************************************************************");
        System.out.println("*   Aluno: João Pedro Ribeiro Andrade - RA 0024312                  *");
        System.out.println("*   Classe: JPR29 - Contar dígitos de um número                     *");
        System.out.println("*********************************************************************\n");
        System.out.println("Abaixo o restante do código\n");

        Scanner scan = new Scanner(System.in);

        System.out.print("Digite um número positivo: ");
        int numero = scan.nextInt();

        int contador = 0;

        if (numero == 0) {
            contador = 1; // o número 0 tem 1 dígito
        } else {
            while (numero > 0) {
                numero = numero / 10;
                contador++;
            }
        }

        System.out.println("O número digitado tem " + contador + " dígito(s).");

        scan.close();
	}

}
