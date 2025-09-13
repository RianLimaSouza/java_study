package exe1;

import java.util.Scanner;
import java.util.Locale;

public class exercicios3 {
	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		
		System.out.println("Digite seu numero: ");
		int number_employee = sc.nextInt();
		
		System.out.println("Digite o valor da sua hora trabalhada: ");
		double value_hour_work = sc.nextDouble();
		
		System.out.println("Quantas horas você trabalha: ");
		double hours_work = sc.nextDouble();
		
		double salary = value_hour_work * hours_work;
		
		System.out.printf("NUMBER: %d %nSALARY: %.2f", number_employee, salary);
		
		sc.close();
	}
}
