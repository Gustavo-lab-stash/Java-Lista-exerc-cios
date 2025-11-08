package Lista_IF;

import java.util.Scanner;

public class GDB02 {

	public static void main(String[] args) {
		
		System.out.println("*******************************************");
		System.out.println("* Aluno: Gustavo Dias Bezerra-RA 0024822 *");
		System.out.println("Classe GDB02 -Par ou ímpar");
		System.out.println("*******************************************");
		
		
		
		int n1;
		Scanner sc=new Scanner(System.in);
		System.out.print("Escolha um número: ");
		n1=sc.nextInt();
		int div= (n1%2);
		
		if(div==0){
			System.out.println("O número é Par");
		}
		
		else {
			System.out.println("O número é ímpar");
		}
	}

}
