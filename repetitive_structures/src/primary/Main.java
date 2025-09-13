// Utilize the loops with while
// The loop will continue until the user enter 0
// Inputs: 5, 2, and 4. The result should be 11

package primary;

import java.util.Locale;
import java.util.Scanner;


public class Main {
	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		int x = sc.nextInt();
		int sum_of_while = 0;
		
		while (x != 0) {
			sum_of_while += x;
			System.out.print("Enter any number: ");
			x = sc.nextInt();
		}
		
		System.out.printf("END %d", sum_of_while);
		
		sc.close();
	}
	
}
