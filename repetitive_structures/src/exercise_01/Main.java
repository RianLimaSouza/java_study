package exercise_01;

import java.util.Scanner;
import java.util.Locale;

public class Main {
	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		 int correct_password = 2002;
		 
		 System.out.print("Enter the Password: ");
		 int password_input = sc.nextInt();
		 
		 while (correct_password != password_input) {
			 System.out.printf("Acess denied%n");
			 System.out.print("Enter the Password: ");
			 password_input = sc.nextInt();
		 }
			 
		 System.out.printf("Acess granted%n");
		 
		sc.close();
	}
}
