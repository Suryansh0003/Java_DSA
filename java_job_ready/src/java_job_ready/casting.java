package java_job_ready;

public class casting {
	public static void main(String[] args) {

		double num = 23.05;
		int num2 = (int) num;

		System.out.println(num2);

		byte a = 45;
		byte b = 30;
		int c = a + b;
		System.out.println(c);

		char ch = 'A';

		int val = ch;

		System.out.println(val);

		String str = "250";
		int va = Integer.parseInt(str);
		System.out.println(va + 50);
		System.out.println("______________________________________");

		int aa = 15;
		int ba = 4;

		System.out.println(aa / ba);
		System.out.println(aa % ba);

		int x = 5;
		System.out.println(x++);
		System.out.println(++x);

		System.out.println("Score: " + 10 + 20);
		System.out.println(10 + 20 + " Score");

		boolean eligible = (aa > 10) && (ba < 1);
		System.out.println(eligible);

		int marks = 82;
		int choise = 2;

		if (marks >= 80) {
			System.out.println("Grade: A+");
		} else {
			System.out.println("A");
		}

		String result = switch (choise) {
		case 1 -> "not selected";
		case 2 -> "Selected : view profile";
		default -> "invalid choise";

		};
		System.out.println(result);

//		for(int i =1;i<=6;i++) {
//			for(int j=1;j<=i;j++) {
//				System.out.print("*");
//			}
//			System.out.println();
//		}

		int sum = 0;

		for (int i = 1; i < 10; i++) {
			sum += i;

		}
		System.out.println(sum);

		System.out.println("________________________________");

		int n = 5;
		long fact = 1;

		for (int i = 1; i <= n; i++) {
			fact = fact * i;
			System.out.println("Factorial of " + i + "x" + (i - 1) + " = " + fact);

		}
		int count = 0;
		int nums = 3452;

		while (nums > 0) {
			count++;
			nums = nums / 10;

		
		}
		System.out.println(count);
		
		
		
		int mynum=4555;
		int suum=0;
		
		while(mynum>0) {
			int digit=mynum%10;
			suum=suum+digit;
			mynum=mynum/10;
			
			
		}
		if(suum>=20) {
			System.out.println("Re-try with small digits sum is less then and equal to 20");
		
		}
		else {
			System.out.println("Sum of digits are : "+suum);
		}
		
		
		
		int ns=5432;
		int rev = 0;
		while (ns > 0) {
		    int digit = ns % 10;
		    rev = rev * 10 + digit; // Purane number ko 10 se multiply karke naya digit chipkao
		    ns = ns / 10;
		}
		
		System.out.println(rev);
		
		
		int arr[]= {2,3,5,3,2};
		int ans=0;
		for(int X: arr) {
			ans =ans ^X;
			
		}
		System.out.println(ans);
		
		
		
		
		
		
	}
}
