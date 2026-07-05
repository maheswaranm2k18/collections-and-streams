package recussion;

import java.util.ArrayList;
import java.util.List;

public class CombinationSumA {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int arr[] = {2, 3, 6, 7};
		int n = arr.length;
		List<List<Integer>> list = new ArrayList<>();
		ArrayList<Integer> ds = new ArrayList<>();
		int sum = 0;
		int target = 7;
		printff(0, sum, target, ds, arr, n);

	}

	private static void printff(int i, int sum, int target, ArrayList<Integer> ds, int[] arr, int n) {
		// TODO Auto-generated method stub
		if(i == n) {
			if(target == 0) {
				System.out.println(ds);
			}
			return;
		}
		if(arr[i] <= target) {
			ds.add(arr[i]);
			printff(i, sum, target - arr[i], ds, arr, n);
			ds.remove(ds.size()-1);
		}
		printff(i+1, sum, target, ds, arr, n);
		
	}

}
