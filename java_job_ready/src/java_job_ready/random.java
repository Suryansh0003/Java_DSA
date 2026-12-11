package java_job_ready;
import java.util.*;
public class random {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter first number: ");
		double a = sc.nextDouble();

		System.out.print("Enter second number: ");
		double b = sc.nextDouble();

		System.out.print("How many rational numbers: ");
		int n = sc.nextInt();

		double step = (b - a) / (n + 1);

		for (int i = 1; i <= n; i++) {

			double rational = a + (step * i);

			System.out.println(rational);
		}
	}
}
