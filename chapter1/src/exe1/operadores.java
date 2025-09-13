package exe1;

import java.util.Locale;

public class operadores { // + - / * 
	public static void main(String[] args) {
		
		int y = 32;
		double x = 10.37859;
		
		System.out.print("Olá");
		System.out.println("Oi");
		System.out.println(y); 
		System.out.printf("%.2f%n", x);
		Locale.setDefault(Locale.US);
		System.out.printf("%.2f%n", x);
		
		
		System.out.println("Resultado =" + x + "metros");
		System.out.printf("Resultado = %.2f metros e %d centimetros", x, y);
	}
	
}
