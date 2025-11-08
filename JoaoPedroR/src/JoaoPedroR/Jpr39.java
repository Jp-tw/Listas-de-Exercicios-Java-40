package JoaoPedroR;
import java.util.Scanner;

public class Jpr39 {

    public static void main(String[] args) {

        System.out.println("*********************************************************************");
        System.out.println("*   Aluno: João Pedro Ribeiro Andrade - RA 0024312                  *");
        System.out.println("*   Classe: JPR39 - Validar número entre 1 e 5 (DO...WHILE)         *");
        System.out.println("*********************************************************************\n");
        System.out.println("Abaixo o restante do código\n");

        Scanner scan = new Scanner(System.in);
        int numero;

        do {
            System.out.print("Digite um número entre 1 e 5: ");
            numero = scan.nextInt();

            if (numero < 1 || numero > 5) {
                System.out.println("Número inválido! Tente novamente.\n");
            }

        } while (numero < 1 || numero > 5);

        System.out.println("\nNúmero válido! Você digitou: " + numero);

        scan.close();
    }
}
