package Lista_DoWhile;

import java.util.Scanner;

public class GDB37 {

	public static void main(String[] args) {
		
		
		System.out.println("*******************************************");
		System.out.println("* Aluno: Gustavo Dias Bezerra-RA 0024822 *");
		System.out.println("Classe GDB40 -Número maior");
		System.out.println("*******************************************");
		
		
        Scanner sc = new Scanner(System.in);
        int numero;

        do {
            System.out.print("Digite um número entre 1 e 5: ");
            numero = sc.nextInt();

            if (numero < 1 || numero > 5) {
                System.out.println("Número inválido! Tente novamente.\n");
            }

        } while (numero < 1 || numero > 5);

        System.out.println("Número válido! Você digitou: " + numero);
	}

}
