package recussion;

import java.util.ArrayList;

public class SubSequenceE {

	//It will not go for there recussion call after we get one match we restrict here.
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[] = {1, 1, 2};
		ArrayList<Integer> list = new ArrayList<>();
		int n = arr.length;
		int target = 3;
		int sum =  0;
		System.out.println(n);
		printfun(0, arr, list, n, sum, target);

	}

	private static boolean printfun(int i, int[] arr, ArrayList<Integer> list, int n, int sum, int target) {
		// TODO Auto-generated method stub
		
		if(i == n) {
//			for(int e : list) {
			if(sum == target) {
				System.out.print(list);
				return true;
			}
//			}
//			if(list.size() == 0) {
//				System.out.println("{}");
//			}
			else return false;
		}
		sum += arr[i];
		list.add(arr[i]);
		if(printfun(i+1, arr, list, n, sum, target) == true) {
			return true;
		}
		list.remove(list.size() - 1);
		sum -= arr[i];
		if(printfun(i+1, arr, list, n, sum, target) == true) {
			return true;
		}
		
		return false;
		
	}

}
