package primary;

import java.util.Locale;
import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Write the width: ");
		double width = sc.nextDouble();
		
		System.out.print("Write the length: ");
		double length = sc.nextDouble();
		
		System.out.print("Write the squaremeter: ");
		double squaremeter = sc.nextDouble();
		
		double area = width * length;
		double price = area * squaremeter;
		
		String name = "Rian";
		
		System.out.printf("AREA = %.2f %s%n", area, name);
		System.out.printf("PRICE = %.2f%n", price);
		
		sc.close();
	}
}
