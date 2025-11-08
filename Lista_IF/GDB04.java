package Lista_IF;

import java.util.Scanner;

public class GDB04 {

	public static void main(String[] args) {

		
		System.out.println("*******************************************");
		System.out.println("* Aluno: Gustavo Dias Bezerra-RA 0024822 *");
		System.out.println("Classe GDB04 -Pode votar?");
		System.out.println("*******************************************");
		
		
		
		
		int idade;
	Scanner sc=new Scanner(System.in);
	System.out.print("Qual sua idade?");
	idade=sc.nextInt();
	
	if(idade<16) {
		System.out.println("Você ainda não pode votar");
	}
	
	else {
		System.out.println("Você pode votar");
	}
	
		
	}

}
