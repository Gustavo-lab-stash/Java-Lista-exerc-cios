package Lista_IF;

import java.util.Scanner;

public class GDB05 {

	public static void main(String[] args) {
		
		System.out.println("*******************************************");
		System.out.println("* Aluno: Gustavo Dias Bezerra-RA 0024822 *");
		System.out.println("Classe GDB05 -Notas e aprovação");
		System.out.println("*******************************************");
		
		float nota1,nota2,nota3,nota4,nota5;
		Scanner sc=new Scanner(System.in);
		
		
		System.out.print("Qual foi sua nota no primeiro bimestre? ");
		nota1=sc.nextFloat();
		System.out.print("Qual foi sua nota no segundo bimestre? ");
		nota2=sc.nextFloat();
		System.out.print("Qual foi sua nota no terceiro bimestre? ");
		nota3=sc.nextFloat();
		System.out.print("Qual foi sua nota no quarto bimestre? ");
		nota4=sc.nextFloat();
		System.out.print("Qual foi sua nota no quinto bimestre? ");
		nota5=sc.nextFloat();
		float media=(nota1+nota2)+(nota3+nota4+nota5)/5;
		
		
	if(media<5) {
		System.out.println("Sua nota foi "+media+" Você Não foi aprovado");
	}
	
	else {
		System.out.println("Sua nota foi " +media+ " Você foi Aprovado");
	}

	}

}
