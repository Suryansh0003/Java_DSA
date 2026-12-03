package DSa;

public class Array_reversal__ {
	public static void main(String[] args) {

		int arr[] = { 2, 3, 4, 6, 7, 8 };
		int temp;
		int n=arr.length;
		for (int i = 0; i < n/2; i++) {
			
			temp=arr[i];
			arr[i]=arr[n-i-1];
			arr[n-i-1] =temp;
			
			
			

		}
		for(int i =0;i<arr.length;i++) {
			System.out.print(arr[i]+" ");
		}
		System.out.println();
		
	}
}
