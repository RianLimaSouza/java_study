package exe1;

public class operacoes_matematicas {
	public static void main(String[] args) {
		/* A = Math.sqrt(); // raiz quadrada
		B = Math.pow(0, 0); // elevado a x
		C = Math.abs(0); // valor absotulo
		
		*/
		
		double A = 16.0;
		double B = 3.0;
		double C = -5.0;
		double A1;
		
		A1 = Math.sqrt(A);
		B = Math.pow(A, B);
		C = Math.abs(C);
		
		System.out.printf("A raiz quadrada de %f é %.2f", A, A1);
		
	}
}
