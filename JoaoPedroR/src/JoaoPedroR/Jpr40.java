package JoaoPedroR;
import java.util.Scanner;

public class Jpr40 {

    public static void main(String[] args) {

        System.out.println("*********************************************************************");
        System.out.println("*   Aluno: João Pedro Ribeiro Andrade - RA 0024312                  *");
        System.out.println("*   Classe: JPR40 - Ler números e mostrar o maior (até digitar negativo) *");
        System.out.println("*********************************************************************\n");
        System.out.println("Abaixo o restante do código\n");

        Scanner scan = new Scanner(System.in);

        int numero;
        int maior = 0;
        boolean primeiroNumero = true;

        do {
            System.out.print("Digite um número (negativo para encerrar): ");
            numero = scan.nextInt();

            if (numero >= 0) {
                if (primeiroNumero || numero > maior) {
                    maior = numero;
                    primeiroNumero = false;
                }
            }

        } while (numero >= 0);

        if (primeiroNumero) {
            System.out.println("\nNenhum número positivo foi digitado.");
        } else {
            System.out.println("\nO maior número digitado foi: " + maior);
        }

        scan.close();
    }
}
