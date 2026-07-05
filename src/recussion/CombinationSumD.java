package recussion;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CombinationSumD {

	//this method will print all possible ways
	private static void findCombination(int index, int[] arr, int target, List<List<Integer>> ans, List<Integer> ds) {
		if(index == arr.length) {
			if(target == 0) {
				ans.add(new ArrayList<>(ds));
			}
			return;
		}
		if(arr[index] <= target) {
			ds.add(arr[index]);
			findCombination(index, arr, target - arr[index], ans, ds);
			ds.remove(ds.size()-1);
		}
		findCombination(index+1, arr, target, ans, ds);
	}

	public static List<List<Integer>> combinationSum2(int[] candidates, int target) {
		List<List<Integer>> ans = new ArrayList<>();
		//         Arrays.sort(candidates);
		findCombination(0, candidates, target, ans, new ArrayList<>());
		return  ans;
	}

	public static int permutations(int[] nums, int target){

		if(target == 0){
			return 1;
		}
		if(target<0){
			return 0;
		}

		int count = 0 ;
		for(int i=0; i<nums.length; i++){
			count+= permutations(nums, target-nums[i]);
		}
		return count;
	}

	public static int permutationss(int[] nums, int target, List<Integer> ds){

		if(target == 0){
			System.out.println(ds);
			ds.removeAll(ds);
			return 1;
		}
		if(target<0){
			return 0;
		}

		int count = 0 ;
		for(int i=0; i<nums.length; i++){
			ds.add(nums[i]);
			count+= permutationss(nums, target-nums[i], ds);
			ds.add(nums[i]);
		}
		return count;
	}

	private static void findCombination2(int index, int[] arr, int target, List<List<Integer>> ans, List<Integer> ds) {
		if(target == 0) {
			System.out.println(ds);
			ans.add(new ArrayList<>(ds));
			return;
		}
		for(int i = 0; i < arr.length; i++) {
			//      if(i > index && arr[i] == arr[i-1]) continue;
			//      if(arr[index] > target) break;
			ds.add(arr[i]);
			findCombination2(i, arr, target - arr[i], ans, ds);
			ds.remove(ds.size()-1);
//			findCombination2(i+1, arr, target + arr[i], ans, ds);
		}
	}

	public static List<List<Integer>> combinationSum22(int[] candidates, int target) {
		List<List<Integer>> ans = new ArrayList<>();
		//     Arrays.sort(candidates);
		findCombination2(0, candidates, target, ans, new ArrayList<>());
		return  ans;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[] = {1, 2, 3};
		int target = 4;
		List<List<Integer>> ans = combinationSum2(arr, target);
		System.out.println("***********************"+ans);
		System.out.println(permutations(arr, target));
		List<Integer> ds = new ArrayList<>();
		System.out.println(permutationss(arr, target, ds));
		List<List<Integer>> ans1 = combinationSum22(arr, target);
		System.out.println(ans1);

	}

}
