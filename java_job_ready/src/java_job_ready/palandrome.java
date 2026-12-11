package java_job_ready;

public class palandrome {

	public static void main(String[] args) {

		int number = 11211;
		int original = number;
		int reverse = 0;

		while (number > 0) {
			int digit = number % 10;
			reverse = reverse * 10 + digit;
			number /= 10;

		}

		if (original == reverse) {
			System.out.println("It is palandrome");
		} else {
			System.out.println("This is not palandrome");
		}

		for (int i = 12; i >= 1; i--) {
			for (int j = 1; j <= i; j++) {
				System.out.print(j+" ");
			}
			System.out.println();
		}
		

		for (int i = 1; i <= 12; i++) {
			for (int j = 1; j <=i; j++) {
				System.out.print(j+" ");
			}
			System.out.println();
		}

	}
}
