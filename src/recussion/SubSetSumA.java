package recussion;

import java.util.ArrayList;
import java.util.List;

public class SubSetSumA {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[] = {3, 1, 2};
		int sum = 0;
		List<Integer> sumList = new ArrayList<>();
		printSum(0, arr, sum, sumList);
		System.out.println(sumList);
	}

	private static void printSum(int i, int[] arr, int sum, List<Integer> sumList) {
		// TODO Auto-generated method stub
		if(i == arr.length) {
			sumList.add(sum);
			return;
		}
		printSum(i+1, arr, sum + arr[i], sumList);
		printSum(i+1, arr, sum, sumList);
	}

}
