package Lista_while;

public class GDB26 {

	public static void main(String[] args) {
		
		
		System.out.println("*******************************************");
		System.out.println("* Aluno: Gustavo Dias Bezerra-RA 0024822 *");
		System.out.println("Classe GDB26 -Número primo com while");
		System.out.println("*******************************************");
		
		
		
        int i = 1;
        int soma = 0;

        while (i <= 100) {
            if (i % 2 == 0) { 
                soma += i;
            }
            i++;
        }

        System.out.println("A soma dos números pares entre 1 e 100 é: " + soma);
	}

}
