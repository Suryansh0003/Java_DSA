package DSa;

import java.util.HashSet;

public class Duplicate_elemement_java {
	public static void main(String[] args) {

		
		int arr[]= {21,22,23,4,5,6,21};
		
		HashSet<Integer> set = new HashSet<Integer>();
		
		for(int num:arr) {
			if(set.contains(num)) {
				System.out.println("Duplicate : "+num);
				break;
				
			}
			set.add(num);
			
		}
//		
//		boolean flag=false;
//		
//		for(int num: arr) {
//			if(set.contains(num)){
//				flag=true;
//				break;
//			}
//			set.add(num);
//			
//				
//		}
//		
//		if(flag) {
//			System.out.println("found");
//		}
//		else {
//			System.out.println("NOt found");
//		}
//		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
//		
//		for(int i =0;i<arr.length;i++) {
//			for(int j=i+1;i<arr.length;j++) {
//				if(arr[i]==arr[j]) {
//					System.out.println(arr[i]);
//					break;
//				}
//			}
//		}
	}
}
