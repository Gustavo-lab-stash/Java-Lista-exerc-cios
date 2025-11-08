package Lista_while;

import java.util.Scanner;

public class GDB28 {

	public static void main(String[] args) {
		
		
		
		System.out.println("*******************************************");
		System.out.println("* Aluno: Gustavo Dias Bezerra-RA 0024822 *");
		System.out.println("Classe GDB30 - Menu ate escolher sair");
		System.out.println("*******************************************");
		
		
		
		int op;
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("//// Menu /////");
		System.out.println("Opção 1: Dizer olá");
		System.out.println("Opção 2:Dizer tchau");
		System.out.println("Opção 3: Sair");
		
		System.out.println("Digite a opção");
		op=sc.nextInt();
		
		
		while (op!=3) {
			System.out.println("//// Menu /////");
			System.out.println("Opção 1: Dizer olá");
			System.out.println("Opção 2:Dizer tchau");
			System.out.println("Opção 3: Sair");
			
			System.out.println("Digite a opção");
			op=sc.nextInt();
		}
		
		if(op==1) {
			System.out.println("Olá");
		}
		
		else if(op==2) {
			System.out.println("tchau");
		}
		
		else {
			System.out.println("até a próxima");
		}
		}
	}

