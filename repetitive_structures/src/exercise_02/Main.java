package exercise_02;

import java.util.Locale;
import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.printf("Coordenada X: ");
		int x = sc.nextInt();
		
		System.out.printf("Coordenada Y: ");
		int y = sc.nextInt();
		
		while (x != 0 && y != 0) {
			if (x > 0 && y > 0) {
				System.out.printf("Primeiro quadrante%n");
			} else if (x < 0 && y > 0) {
				System.out.printf("Segundo quadrante%n");
			} else if(x < 0 && y < 0) {
				System.out.printf("Terceiro quadrante%n");
			} else {
				System.out.printf("Quarto quadrante%n");
			}
			System.out.printf("Coordenada X: ");
			x = sc.nextInt();
			
			System.out.printf("Coordenada Y: ");
			y = sc.nextInt();
		}
		
		
		
		sc.close();
	}
}
