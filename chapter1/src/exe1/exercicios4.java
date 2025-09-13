package exe1;

import java.util.Locale;
import java.util.Scanner;

public class exercicios4 {
	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.println("PRODUTO 1: ");
		int code_product1 = sc.nextInt();
		int quantity_product1 = sc.nextInt();
		double value_product1 = sc.nextDouble();
		
		System.out.println("PRODUTO 2: ");
		int code_product2 = sc.nextInt();
		int quantity_product2 = sc.nextInt();
		double value_product2 = sc.nextDouble();
		
		double resultado = (quantity_product1 * value_product1) + (quantity_product2 * value_product2);
		System.out.printf("VALOR A PAGAR R$ %.2f", resultado);
		
		sc.close();
	}
}
