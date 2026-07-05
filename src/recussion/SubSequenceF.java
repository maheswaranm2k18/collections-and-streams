package recussion;

import java.util.ArrayList;

public class SubSequenceF {

	//Count the sub sequence sum
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[] = {1, 1, 2};
		ArrayList<Integer> list = new ArrayList<>();
		int n = arr.length;
		int target = 3;
		int sum =  0;
		System.out.println(n);
		System.out.println(printfun(0, arr, list, n, sum, target));

	}

	private static int printfun(int i, int[] arr, ArrayList<Integer> list, int n, int sum, int target) {
		// TODO Auto-generated method stub
		
		if(i == n) {
//			for(int e : list) {
			if(sum == target) {
//				System.out.print(list);
				return 1;
			}
//			}
//			if(list.size() == 0) {
//				System.out.println("{}");
//			}
			else return 0;
		}
		sum += arr[i];
		list.add(arr[i]);
		int l = printfun(i+1, arr, list, n, sum, target);
		
		list.remove(list.size() - 1);
		sum -= arr[i];
		int r = printfun(i+1, arr, list, n, sum, target);
		
		return l + r;
		
	}

}
