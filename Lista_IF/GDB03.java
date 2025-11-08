package Lista_IF;

import java.util.Scanner;

public class GDB03 {

	public static void main(String[] args) {
		
		System.out.println("*******************************************");
		System.out.println("* Aluno: Gustavo Dias Bezerra-RA 0024822 *");
		System.out.println("Classe GDB03 -Maior entre 2 números");
		System.out.println("*******************************************");
		

		
	int n1,n2;
	
	Scanner sc= new Scanner(System.in);
	System.out.print("Escolha um número: ");
	n1=sc.nextInt();
	System.out.print("Escolha outro: ");
	n2=sc.nextInt();
	
	
	if(n1>n2){
		System.out.println("O número "+n1+" é maior que "+n2);
	}

	else {
		System.out.println("O número "+n2+" é maior que "+n1);
	}
	}

}
