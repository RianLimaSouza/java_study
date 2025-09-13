package exe1;

import java.util.Locale;

public class formatacaotexto {
	public static void main(String[] args) {
		String nome = "Maria";
		int idade = 10;
		double renda = 4000.0;
		
		
		Locale.setDefault(Locale.US);
		System.out.printf("%s tem %d anos de idade, e recebe %.2f de renda passiva%n", nome, idade, renda);
	}
		
}
