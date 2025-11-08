package Lista_For;

import java.util.Scanner;

public class GDB15 {

	public static void main(String[] args) {
		
		
		System.out.println("*******************************************");
		System.out.println("* Aluno: Gustavo Dias Bezerra-RA 0024822 *");
		System.out.println("Classe GDB15 -Fatorial de um número");
		System.out.println("*******************************************");
		
		
		
		int n;
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Escolha um número: ");
		n=sc.nextInt();
		int fat=1;
		for(int i=1;i<=n;i++) {
		fat*=i;
			System.out.println("O fatorial de " +n+ " é : " +fat);
			
		}

	}

}
