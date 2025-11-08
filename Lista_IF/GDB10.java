package Lista_IF;

import java.util.Scanner;

public class GDB10 {

	public static void main(String[] args) {
		
		System.out.println("*******************************************");
		System.out.println("* Aluno: Gustavo Dias Bezerra-RA 0024822 *");
		System.out.println("Classe GDB10 -Ano bissexto");
		System.out.println("*******************************************");
		
		
Scanner sc=new Scanner(System.in);

int ano;
System.out.print("Digite um ano:");
ano=sc.nextInt();

int bissexto=ano%4;

if(bissexto!=0) {
	
	System.out.println("O ano não é bissexto");
}

else {
	System.out.println("O ano é bissexto");
}



	}

}
