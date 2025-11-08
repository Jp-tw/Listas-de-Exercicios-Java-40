package JoaoPedroR;
import java.util.Scanner;

public class Jpr27 {

    public static void main(String[] args) {

        System.out.println("*********************************************************************");
        System.out.println("*   Aluno: João Pedro Ribeiro Andrade - RA 0024312                  *");
        System.out.println("*   Classe: JPR27 - Quantidade de números ímpares digitados         *");
        System.out.println("*********************************************************************\n");
        System.out.println("Abaixo o restante do código\n");

        Scanner scan = new Scanner(System.in);

        int contador = 1;
        int qtdImpares = 0;

        while (contador <= 10) {
            System.out.print("Digite o " + contador + "º número: ");
            int numero = scan.nextInt();

            if (numero % 2 != 0) {
                qtdImpares++;
            }

            contador++;
        }

        System.out.println("\nQuantidade de números ímpares digitados: " + qtdImpares);

        scan.close();
    }
}
