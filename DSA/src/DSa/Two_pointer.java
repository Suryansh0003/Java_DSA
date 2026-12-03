package DSa;

import java.util.Arrays;

public class Two_pointer {
	public static void main(String[] args) {
		int arr[] = { 5, 10, 13, 12, 9, 3 };
		Arrays.sort(arr);
		int target = 15;

		int left = 0;
		int right = arr.length - 1;
		while (left < right) {
			int sum = arr[left] + arr[right];

			if (sum == target) {
				System.out.println("Found: " + arr[left] + " + " + arr[right]);
				System.out.println("Target sum is ; " + sum);
				break;
			} else if (sum < target) {
				left++;
			} else {
				right--;

			}
		}

	}
}
