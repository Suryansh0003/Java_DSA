package DSa;

public class Missing_number {
	public static void main(String[] args) {
		int arr[] = { 1, 2, 3, 5, 6, 7 };
		int n = arr.length;
		int expected_sum = 1;

		int a1 = arr[arr.length - 1];
		expected_sum = a1 * (a1 + 1) / 2;
		System.out.println("Expected sum = " + expected_sum);

		int actual_sum = 0;
		for (int i = 0; i < arr.length; i++) {
			actual_sum += arr[i];

		}
		System.out.println("Actual sum =" + actual_sum);
		int missing_value = expected_sum - actual_sum;
		System.out.println("missing value = " + missing_value);

	}
}
