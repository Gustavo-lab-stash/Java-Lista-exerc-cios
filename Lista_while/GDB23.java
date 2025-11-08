package Lista_while;

import java.util.Scanner;

public class GDB23 {

	public static void main(String[] args) {
		
		
		System.out.println("*******************************************");
		System.out.println("* Aluno: Gustavo Dias Bezerra-RA 0024822 *");
		System.out.println("Classe GDB23 -Senha correta");
		System.out.println("*******************************************");
		
		
		int num;
		Scanner sc=new Scanner(System.in);
		
		System.out.println("escolha um número");
		num=sc.nextInt();
		
		while(num<0) {
			System.out.println("escolha um número");
			num=sc.nextInt();
			
		}
		System.out.println("O número é positivo");

	}

}
