package Lista_IF;

import java.util.Scanner;

public class GDB07 {

	public static void main(String[] args) {
		
		
		System.out.println("*******************************************");
		System.out.println("* Aluno: Gustavo Dias Bezerra-RA 0024822 *");
		System.out.println("Classe GDB07 -Triângulo válido");
		System.out.println("*******************************************");
		
		
		
		
		
	 int a,b,c;
	 Scanner sc=new Scanner(System.in);
	 System.out.print("Qual o valor do lado A? ");
	 a=sc.nextInt();
	 System.out.print("Qual o valor do lado B? ");
	 b=sc.nextInt();
	 System.out.print("Qual o valor do lado C? ");
	 c=sc.nextInt();
	 
	
	 
	 if((a+b)>c&&(a+c)>b&&(b+c)>a) {
		 System.out.println("O triângulo é válido");
	 }
	 else {
		 System.out.println("O triângulo não é válido");
	 }

	}

}
