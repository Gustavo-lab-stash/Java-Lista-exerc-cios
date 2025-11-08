package Lista_For;

import java.util.Scanner;

public class GDB20 {

	public static void main(String[] args) {
		
		
		
		System.out.println("*******************************************");
		System.out.println("* Aluno: Gustavo Dias Bezerra-RA 0024822 *");
		System.out.println("Classe GDB20 -Fibonacci");
		System.out.println("*******************************************");
		
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o número de termos da sequência: ");
        int n = sc.nextInt();

        int primeiro = 0, segundo = 1;

        System.out.println("Sequência de Fibonacci com " + n + " termos:");

        for (int i = 1; i <= n; i++) {
            System.out.print(primeiro + " ");

            int proximo = primeiro + segundo;
            primeiro = segundo;
            segundo = proximo;

	}

}
}
