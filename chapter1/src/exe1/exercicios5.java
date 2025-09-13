package exe1;

import java.util.Scanner;
import java.util.Locale;

public class exercicios5 {
	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Informe os três valores: ");
		double A = sc.nextDouble();
		double B = sc.nextDouble();
		double C = sc.nextDouble();
		
		double area_triangle = A*C;
		double area_circle = 3.14159 * (Math.pow(C, 2));
		double area_trapezoid = ((A+B)*C)/2;
		double area_square = Math.pow(B, 2);
		double area_rectangle = A*B;
		
		System.out.printf("TRIANGULO: %.3f %nCIRCULO: %.3f %nTRAPEZIO: %.3f %nQUADRADO: %.3f %nRECTANGLE: %.3f", area_triangle, area_circle, area_trapezoid, area_square, area_rectangle);
		
		sc.close();
	}
}
