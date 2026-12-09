package java_job_ready;

import java.util.Scanner;

public class Random__programs {
	public static void main(String[] args) {
		int n = 6;

		// --- Upar wala hissa (Decreasing Rows) ---
		for (int i = n; i >= 1; i--) {
		    // 1. Left side numbers
		    for (int j = 1; j <= i; j++) {
		        System.out.print(j + "\t");
		    }
		    
		    // 2. Beech ke Spaces
		    for (int s = 1; s <= 2 * (n - i); s++) {
		        System.out.print("\t");
		    }
		    
		    // 3. Right side numbers (Reverse)
		    for (int j = i; j >= 1; j--) {
		        System.out.print(j + "\t");
		    }
		    System.out.println();
		}

		// --- Neeche wala hissa (Increasing Rows) ---
		for (int i = 1; i <= n; i++) {
		    // 1. Left side numbers
		    for (int j = 1; j <= i; j++) {
		        System.out.print(j + "\t");
		    }
		    
		    // 2. Beech ke Spaces
		    for (int s = 1; s <= 2 * (n - i); s++) {
		        System.out.print("\t");
		    }
		    
		    // 3. Right side numbers (Reverse)
		    for (int j = i; j >= 1; j--) {
		        System.out.print(j + "\t");
		    }
		    System.out.println();
		}
		

	}
}
