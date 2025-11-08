package Lista_DoWhile;

import java.util.Scanner;

public class GDB33 {

	public static void main(String[] args) {
		
		System.out.println("*******************************************");
		System.out.println("* Aluno: Gustavo Dias Bezerra-RA 0024822 *");
		System.out.println("Classe GDB35 -número positivo obrigatório");
		System.out.println("*******************************************");
		
        Scanner sc = new Scanner(System.in);
        int numero;

        do {
            System.out.print("Digite um número positivo: ");
            numero = sc.nextInt();

            if (numero <= 0) {
                System.out.println("Número inválido! Tente novamente.\n");
            }

        } while (numero <= 0);

        System.out.println("Número válido digitado: " + numero);

	}

}
