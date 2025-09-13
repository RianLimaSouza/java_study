package estruturas_condicionais;
import java.util.Locale;
import java.util.Scanner;


public class aula_03 {
	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Informe o numero: ");
		int dia_semana = sc.nextInt();
		
		if (dia_semana == 1) {
			System.out.println("Domingo");
		} else if (dia_semana == 2) {
			System.out.println("Segunda-feira");
		} else if (dia_semana == 3) {
			System.out.println("Terça-feira");
		} else if (dia_semana == 4) {
			System.out.println("Quarta-feira");
		} else if (dia_semana == 5) {
			System.out.println("Quinta-feira");
		} else if (dia_semana == 6) {
			System.out.println("Sexta-feira");
		} else {
			System.out.println("Sabado");
		}
		
		sc.close();
	}
}
