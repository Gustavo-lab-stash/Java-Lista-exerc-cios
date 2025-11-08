package Lista_while;

import java.util.Scanner;

public class GDB25 {

	public static void main(String[] args) {
		
		
		
		System.out.println("*******************************************");
		System.out.println("* Aluno: Gustavo Dias Bezerra-RA 0024822 *");
		System.out.println("Classe GDB25 -Tabuada while");
		System.out.println("*******************************************");
		
		
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número: ");
        int numero = sc.nextInt();

        int i = 1;
        int divisores = 0;

        while (i <= numero) {
            if (numero % i == 0) {
                divisores++;
            }
            i++;
        }

        if (divisores == 2) {
            System.out.println(numero + " é primo.");
        } else {
            System.out.println(numero + " não é primo.");

	}

}
}
