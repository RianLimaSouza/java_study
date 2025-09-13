package exe1;

import java.util.Scanner;

public class exercicios2 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Digite um valor: ");
		int A_ = sc.nextInt();		
		
		System.out.println("Digite outro valor: ");
		int B = sc.nextInt();
		
		System.out.println("Digite outro valor: ");
		int C = sc.nextInt();
		
		System.out.println("Digite outro valor: ");
		int D = sc.nextInt();
		
		double resultado = (A_*B) - (C*D);
		
		System.out.printf("DIFERENÇA = %.0f", resultado);
		
		sc.close();
	}
}
