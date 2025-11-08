package Lista_IF;

import java.util.Scanner;

public class GDB08 {

	public static void main(String[] args) {
		
		
		
		System.out.println("*******************************************");
		System.out.println("* Aluno: Gustavo Dias Bezerra-RA 0024822 *");
		System.out.println("Classe GDB08 -Login");
		System.out.println("*******************************************");
		
		
		
		
		String login,senha;
		
		String login2,senha2;
		
		Scanner sc=new Scanner(System.in);
		System.out.print("Defina um login: ");
		login=sc.next();
		System.out.print("Defina uma senha:");
		senha=sc.next();
		
		System.out.print("Qual o login? ");
		login2=sc.next();
		System.out.print("Qual a senha? ");
		senha2=sc.next();
		
		if((login2.equals(login)) && (senha2.equals(senha))) {
			System.out.println("Login realizado com sucesso");
		}
		
		else {
			System.out.println("Login inválido");
		}
		
	}

}
