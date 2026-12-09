package java_job_ready;

public class Complex__pattern {
	public static void main(String[] args) {

		int n = 19;
		int mid=(n-1)/2;
//		for (int i = 0; i < n; i++) {
//
//			for (int j = 0; j < n; j++) {
//				if (i == 0 || i == n - 1 || j == n / 2) {
//					System.out.print("*");
//				} else {
//					System.out.print(" ");
//				}
//
//			}
//			System.out.print("   ");
//
////			_________Pattern L______
//			for (int j = 0; j < n; j++) {
//				if (j == 0 || i == n - 1) {
//					System.out.print("*");
//				} else {
//					System.out.print(" ");
//				}
//			}
//			System.out.print("    ");
//			
//		}

//		int[][] arr = { { 1, 2, 3, }, { 4, 5, 6 }, { 7, 8, 9 } } ;
//		
//		for(int i =0;i<arr.length;i++) {
//			for(int j=0;j<arr[i].length;j++) {
//				System.out.print(arr[i][j]+" ");
//			}
//			System.out.println();
//		}
//		for (int i = 0; i < n; i++) {
//			for (int j = 0; j < n; j++) {
//				if (i == j || i + j == n - 1 || i + j == (n - 1) / 2 || i + j == (3 * (n - 1) / 2)) {
//					System.out.print("*");
//				} else {
//					System.out.print(" ");
//				}
//			}
//			System.out.println();
//		}

//		System.out.print("  ");

		for(int i=0;i<n;i++) {
			for(int j=0;j<n;j++) {
				if(i+j==n-1||i==j||i==0||i==n-1||i==(n-1)/2-1||i==(n-1)/2+1||i+j==(n-1)/2||i-j==(n-1)/2||j-i==mid||i+j==3*mid) {
					System.out.print("*");
				}
				else {
					System.out.print(" ");
				}
			}
			System.out.println();
		}

	}
}
