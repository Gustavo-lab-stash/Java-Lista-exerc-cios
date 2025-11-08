package Lista_DoWhile;

import java.util.Scanner;

public class GDB36 {

	public static void main(String[] args) {
		System.out.println("*******************************************");
		System.out.println("* Aluno: Gustavo Dias Bezerra-RA 0024822 *");
		System.out.println("Classe GDB38 -saída com S");
		System.out.println("*******************************************");
	
	        Scanner sc = new Scanner(System.in);
	        char sair;

	        do {
	            System.out.println("\n===== MENU =====");
	            System.out.println("1 - Opção 1");
	            System.out.println("2 - Opção 2");
	            System.out.println("3 - Opção 3");
	            System.out.print("Escolha uma opção: ");
	            int opcao = sc.nextInt();

	            System.out.println("\nVocê escolheu a opção: " + opcao);

	            System.out.print("Deseja sair? (s para sim / qualquer tecla para continuar): ");
	            sair = sc.next().toLowerCase().charAt(0); 

	        } while (sair != 's');

	        System.out.println("\nPrograma encerrado.");

	}

}
