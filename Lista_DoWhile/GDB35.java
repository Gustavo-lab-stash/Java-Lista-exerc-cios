package Lista_DoWhile;

import java.util.Scanner;

public class GDB35 {

	public static void main(String[] args) {
		
		
		
		System.out.println("*******************************************");
		System.out.println("* Aluno: Gustavo Dias Bezerra-RA 0024822 *");
		System.out.println("Classe GDB37 -múltiplo de 10");
		System.out.println("*******************************************");
		
		
        Scanner sc = new Scanner(System.in);
        int numero;
        int soma = 0;

        do {
            System.out.print("Digite um número: ");
            numero = sc.nextInt();

            if (numero % 10 != 0) {
                soma += numero;
            }

        } while (numero % 10 != 0);

        System.out.println("\nVocê digitou um múltiplo de 10!");
        System.out.println("Soma total dos números digitados antes: " + soma);
	}

}
