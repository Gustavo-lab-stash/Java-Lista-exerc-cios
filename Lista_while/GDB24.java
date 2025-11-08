package Lista_while;

import java.util.Scanner;

public class GDB24 {

	public static void main(String[] args) {
		
		
		System.out.println("*******************************************");
		System.out.println("* Aluno: Gustavo Dias Bezerra-RA 0024822 *");
		System.out.println("Classe GDB24 -Verificar se um número é positivo");
		System.out.println("*******************************************");
		
		
		
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número para ver a tabuada: ");
        int numero = sc.nextInt();

        int i = 1;

        System.out.println("Tabuada do " + numero + ":");

        while (i <= 10) {
            System.out.println(numero + " x " + i + " = " + (numero * i));
            i++;
	}

}
}
