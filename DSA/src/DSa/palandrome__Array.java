package DSa;

public class palandrome__Array {
	public static void main(String[] args) {

		int[] arr = { 1, 2, 1, 2, 1 };
		boolean flag = false;
		for (int i = 0; i < arr.length / 2; i++) {
			if (arr[i] != arr[arr.length - i - 1]) {
				flag = true;
				System.out.println("Not palandrome ");
				break;

			}

		}
		if (flag == false) {
			System.out.println("palandorme");
		} 
	}
}
