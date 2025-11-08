package Lista_IF;

import java.util.Scanner;

public class GDB06 {

	public static void main(String[] args) {
		
	
		System.out.println("*******************************************");
		System.out.println("* Aluno: Gustavo Dias Bezerra-RA 0024822 *");
		System.out.println("Classe GDB06 -Múltiplo de 3 e/ou 5");
		System.out.println("*******************************************");
		
		
		
		int n1;
		
		Scanner sc=new Scanner(System.in);
		System.out.print("Digite um número: ");
		n1=sc.nextInt();
		int multi=n1%3;
		
		if (multi==0) {
			System.out.println("O número é múltiplo de 3");
		}
		
		else {
			System.out.println("O número não é múltiplo de 3");
		}
		
		

	}

}
