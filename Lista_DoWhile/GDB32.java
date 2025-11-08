package Lista_DoWhile;

import java.util.Scanner;

public class GDB32 {

	public static void main(String[] args) {
		
		
		
		System.out.println("*******************************************");
		System.out.println("* Aluno: Gustavo Dias Bezerra-RA 0024822 *");
		System.out.println("Classe GDB34 -Pedir senha até acertar");
		System.out.println("*******************************************");

	        Scanner input = new Scanner(System.in);
	        int senha;

	        do {
	            System.out.print("Digite a senha: ");
	            senha = input.nextInt();

	            if (senha != 1111) {
	                System.out.println("Senha incorreta! Tente novamente.\n");
	            }
	        } while (senha != 1111);

	        System.out.println("Acesso liberado!");
	}

}
