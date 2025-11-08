package JoaoPedroR;
import java.util.Scanner;

public class Jpr35 {

    public static void main(String[] args) {

        System.out.println("*********************************************************************");
        System.out.println("*   Aluno: João Pedro Ribeiro Andrade - RA 0024312                  *");
        System.out.println("*   Classe: JPR35 - Número positivo obrigatório (DO...WHILE)        *");
        System.out.println("*********************************************************************\n");
        System.out.println("Abaixo o restante do código\n");

        Scanner scan = new Scanner(System.in);

        int numero;

        do {
            System.out.print("Digite um número positivo: ");
            numero = scan.nextInt();

            if (numero <= 0) {
                System.out.println("Número inválido! Tente novamente.\n");
            }

        } while (numero <= 0);

        System.out.println("\nNúmero válido! Você digitou: " + numero);

        scan.close();
    }
}
