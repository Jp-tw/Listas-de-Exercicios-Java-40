package JoaoPedroR;

import java.util.Scanner;

public class Jpr08 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub


        System.out.println("*********************************************************************");
        System.out.println("*   Aluno: João Pedro Ribeiro Andrade - RA 0024312                  *");
        System.out.println("*   Classe: JPR08 - Login simples                                   *");
        System.out.println("*********************************************************************\n");
        System.out.println("Abaixo o restante do código\n");

        Scanner scan = new Scanner(System.in);

        
        String usuarioCorreto = "Jp";
        String senhaCorreta = "1234";

        System.out.print("Digite o nome de usuário: ");
        String usuario = scan.nextLine();

        System.out.print("Digite a senha: ");
        String senha = scan.nextLine();

        if (usuario.equals(usuarioCorreto) && senha.equals(senhaCorreta)) {
            System.out.println("Login bem-sucedido! Acesso permitido.");
        } else {
            System.out.println("Usuário ou senha incorretos. Acesso negado.");
        }

        scan.close();
    }
	
}