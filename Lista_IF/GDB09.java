package Lista_IF;

import java.util.Scanner;

public class GDB09 {

	public static void main(String[] args) {
		
		
		System.out.println("*******************************************");
		System.out.println("* Aluno: Gustavo Dias Bezerra-RA 0024822 *");
		System.out.println("Classe GDB09 -Ordem crescente");
		System.out.println("*******************************************");
		
		
		
		
		
		int a,b,c;
		Scanner sc=new Scanner(System.in);
		
        System.out.print("Digite o primeiro número: ");
        a= sc.nextInt();

        System.out.print("Digite o segundo número: ");
        b = sc.nextInt();

        System.out.print("Digite o terceiro número: ");
        c = sc.nextInt();

        int menor, meio, maior;

        if (a <= b && a <= c) {
            menor = a;
            if (b <= c) {
                meio = b;
                maior = c;
            } else {
                meio = c;
                maior = b;
            }
        } else if (b <= a && b <= c) {
            menor = b;
            if (a <= c) {
                meio = a;
                maior = c;
            } else {
                meio = c;
                maior = a;
            }
        } else {
            menor = c;
            if (a <= b) {
                meio = a;
                maior = b;
            } else {
                meio = b;
                maior = a;
            }
        }

        System.out.println("Ordem crescente: " + menor + ", " + meio + ", " + maior);
		
	}

}
