package Lista_For;

import java.util.Scanner;

public class GDB19 {

	public static void main(String[] args) {
		
		
		System.out.println("*******************************************");
		System.out.println("* Aluno: Gustavo Dias Bezerra-RA 0024822 *");
		System.out.println("Classe GDB19 -Verificar se um número é primo");
		System.out.println("*******************************************");
		

        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número: ");
        int numero = sc.nextInt();
        int divisores = 0;
        
        for (int i = 1; i <= numero; i++) {
            if (numero % i == 0) {
                divisores++;
            }
        }

        if (divisores == 2) {
            System.out.println(numero + " é primo.");
        } else {
            System.out.println(numero + " não é primo.");

        }
	}
}