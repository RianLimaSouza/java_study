/*
A fórmula para calcular a área de uma circunferência é: area = π . raio2. Considerando para este problema que π = 3.14159:

- Efetue o cálculo da área, elevando o valor de raio ao quadrado e multiplicando por π.

Entrada
A entrada contém um valor de ponto flutuante (dupla precisão), no caso, a variável raio.

Saída
Apresentar a mensagem "A=" seguido pelo valor da variável area, conforme exemplo abaixo, com 4 casas após o ponto decimal. Utilize variáveis de dupla precisão (double). Como todos os problemas, não esqueça de imprimir o fim de linha após o resultado, caso contrário, você receberá "Presentation Error".
 */

package exerbee;

import java.io.IOException;
import java.util.Scanner;
import java.util.Locale;

public class beecrowd_0002 {
	public static void main(String[] args) throws IOExcepetion {
		Scanner sc = new Scanner(System.in).useLocale(Locale.US);;
		System.out.println("Informe o raio: ");
		double raio = sc.nextDouble();
		double area_do_circulo = 3.14159 * Math.pow(raio, 2);
		
		System.out.printf("A=%.4f", area_do_circulo);
		
		sc.close();
	}
}
