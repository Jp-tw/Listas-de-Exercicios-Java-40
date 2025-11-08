package JoaoPedroR;
import java.util.Scanner;

public class Jpr24 {

    public static void main(String[] args) {

        System.out.println("*********************************************************************");
        System.out.println("*   Aluno: João Pedro Ribeiro Andrade - RA 0024312                  *");
        System.out.println("*   Classe: JPR24 - Verificar se um número é positivo               *");
        System.out.println("*********************************************************************\n");
        System.out.println("Abaixo o restante do código\n");

        Scanner scan = new Scanner(System.in);

        int numero = -1;

        while (numero <= 0) {
            System.out.print("Digite um número positivo: ");
            numero = scan.nextInt();

            if (numero <= 0) {
                System.out.println("Número inválido! Tente novamente.\n");
            }
        }

        System.out.println("\nNúmero válido! Você digitou: " + numero);

        scan.close();
    }
}
