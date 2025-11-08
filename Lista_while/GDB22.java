package Lista_while;

import java.util.Scanner;

public class GDB22 {

	public static void main(String[] args) {
		
		
		System.out.println("*******************************************");
		System.out.println("* Aluno: Gustavo Dias Bezerra-RA 0024822 *");
		System.out.println("Classe GDB22 -Soma até digitar 0");
		System.out.println("*******************************************");
		
		
		Scanner sc=new Scanner (System.in);
	
        int numero;
        int soma = 0;

        System.out.print("Digite um número (0 para sair): ");
        numero = sc.nextInt();

        while (numero != 0) {
            soma += numero;

            System.out.print("Digite um número (0 para sair): ");
            numero = sc.nextInt();
        }

        System.out.println("A soma dos números digitados é: " + soma);
			
			
	
			}
		}
		
	


