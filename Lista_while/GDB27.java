package Lista_while;

import java.util.Scanner;

public class GDB27 {

	public static void main(String[] args) {

		System.out.println("*******************************************");
		System.out.println("* Aluno: Gustavo Dias Bezerra-RA 0024822 *");
		System.out.println("Classe GDB27 -ìmpares digitados");
		System.out.println("*******************************************");
		
		
		Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número positivo: ");
        int numero = sc.nextInt();

        int contador = 0;

    
        if (numero == 0) {
            contador = 1;
        } else {
            while (numero > 0) {
                numero = numero / 10; 
                contador++;           
            }
        }

        System.out.println("O número tem " + contador + " dígitos.");

	}

}
