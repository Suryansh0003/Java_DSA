package java_job_ready;

class calc {
	public int add(int a, int b) {
		int result1 = a + b;
		return result1;
	}

	public int add(int a, int b, int c) {
		int result = a + b + c;
		return result;
	}
}

public class method_overloading {

	public static void main(String[] args) {

		calc c = new calc();
		int result = c.add(4, 5);
		int result2 = c.add(23, 21, 34);
		System.out.println(result);
		System.out.println(result2);
		
		

	}
}
