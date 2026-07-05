package leetcode;

public class RunningSumof1dArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = {1, 2, 3, 4};
		int[] arr1 = new int[arr.length];
		for(int i = 0; i<arr.length; i++) {
			for(int j = 0; j<=i; j++) {
				arr1[i] += arr[j];
			}
		}
		for(int i = 0; i<arr1.length; i++) {
			System.out.println(arr1[i]);
		}
	}

}
