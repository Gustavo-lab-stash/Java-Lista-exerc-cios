package Lista_For;

public class GDB18 {

	public static void main(String[] args) {
		
		
		System.out.println("*******************************************");
		System.out.println("* Aluno: Gustavo Dias Bezerra-RA 0024822 *");
		System.out.println("Classe GDB18 -Múltiplos de 3 entre 1 e 30");
		System.out.println("*******************************************");
		
		
		
		
		for(int i=1;i<=30;i++) {
		int multi=(i*i)%3;
		
		if(multi==0) {
		System.out.println("múltiplos de 3: "+i);
		}
		}
	}

}
