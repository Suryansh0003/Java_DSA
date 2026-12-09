package java_job_ready;

import java.util.*;

public class Array__full {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int arr[] = new int[6];
		for (int i = 0; i < arr.length; i++) {
			System.out.println("Enter the nubmer");
			arr[i] = sc.nextInt();

		}

		System.out.println("Arry Elements are : ");
		for (int n : arr) {
			System.out.print(n + " ");
		}
		System.out.println();
		
		

	}
}
