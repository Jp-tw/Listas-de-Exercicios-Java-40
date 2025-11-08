package JoaoPedroR;

import java.util.Scanner;

public class Jpr10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub



		        System.out.println("*********************************************************************");
		        System.out.println("*   Aluno: João Pedro Ribeiro Andrade - RA 0024312                  *");
		        System.out.println("*   Classe: JPR10 - Ano bissexto                                    *");
		        System.out.println("*********************************************************************\n");
		        System.out.println("Abaixo o restante do código\n");

		        Scanner scan = new Scanner(System.in);

		        System.out.print("Digite um ano: ");
		        int ano = scan.nextInt();

		        if ((ano % 4 == 0 && ano % 100 != 0) || (ano % 400 == 0)) {
		            System.out.println("O ano " + ano + " é bissexto.");
		        } else {
		            System.out.println("O ano " + ano + " NÃO é bissexto.");
		        }

		        scan.close();
		    }
		}

