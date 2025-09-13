package exe1;

import java.util.Scanner;

public class exercicios {
	public static void main(String[] args) { // exercicio 1
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Digite um numero: ");
		int A = sc.nextInt();
		
		System.out.println("Digite outro numero: ");
		int B = sc.nextInt();
		
		int resultado = A + B;
		
		System.out.printf("A soma entre %d e %d resultado é %d", A, B, resultado);
		sc.close();
	}
}
