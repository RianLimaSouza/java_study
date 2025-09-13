package estruturas_condicionais;
import java.util.Locale;
import java.util.Scanner;

public class aula_02 {
	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Informe a quantidade de minutos: ");
		int minutos = sc.nextInt();
		double valor_pago = 50.00;
		
		if (minutos > 100) {
			valor_pago += ((minutos-100)*2.00);
			System.out.println("Sua fatura é: ");
			System.out.println(valor_pago);
		}
		else {
			System.out.println("Sua fatura é: ");
			System.out.println(valor_pago);
		}
		
		sc.close();
	}
}

