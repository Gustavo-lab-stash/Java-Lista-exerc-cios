package Lista_IF;

import java.util.Scanner;

public class GDB01 {

	public static void main(String[] args) {
		
	System.out.println("*******************************************");
	System.out.println("* Aluno: Gustavo Dias Bezerra-RA 0024822 *");
	System.out.println("Classe GDB01-Número positivo ou negativo");
	System.out.println("*******************************************");
		
	int n1;
	Scanner sc=new Scanner(System.in);
	
	System.out.print("Escolha um número: ");
 n1=sc.nextInt();
 
 if(n1<0) {
	 System.out.print("O número é negativo");
 }

 else {
	 System.out.print("O número é positivo");
 }
		
	}

}
