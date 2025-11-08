package Lista_DoWhile;

import java.util.Scanner;

public class GDB30 {

	public static void main(String[] args) {
		
		
		
		
		System.out.println("*******************************************");
		System.out.println("* Aluno: Gustavo Dias Bezerra-RA 0024822 *");
		System.out.println("Classe GDB32 -Tabuada");
		System.out.println("*******************************************");
		
		
		
		
		
		int num;
		Scanner sc = new Scanner(System.in);

        System.out.print("Digite um número para ver sua tabuada: ");
         num=sc.nextInt();

        System.out.println("\nTabuada do " + num + ":");

        int i = 1; 
        do {
            System.out.println(num + " x " + i + " = " + (num * i));
            i++;
        } while (i <= 10); 

}
}
