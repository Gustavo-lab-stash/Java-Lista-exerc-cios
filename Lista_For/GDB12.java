package Lista_For;

import java.util.Scanner;

public class GDB12 {

	public static void main(String[] args) {
		
		System.out.println("*******************************************");
		System.out.println("* Aluno: Gustavo Dias Bezerra-RA 0024822 *");
		System.out.println("Classe GDB12 -Tabuada");
		System.out.println("*******************************************");
		
		
		int value;
		int num;
		Scanner sc=new Scanner(System.in);
		System.out.print("Escolha um número:");
		num=sc.nextInt();
		
		for(value=1;value<=10;value++) {
			System.out.println(num+"x"+value+ ":" +num*value);
		}
	
	


	}

}
