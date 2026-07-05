package recussion;

import java.util.ArrayList;

public class SubSequenceB {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[] = {3, 1, 2};
		ArrayList<Integer> list = new ArrayList<>();
		int n = arr.length;
		System.out.println(n);
		printfun(0, arr, list, n);

	}

	private static void printfun(int i, int[] arr, ArrayList<Integer> list, int n) {
		// TODO Auto-generated method stub
		
		if(i == n) {
//			for(int e : list) {
				System.out.print(list);
//			}
//			if(list.size() == 0) {
//				System.out.println("{}");
//			}
			return;
		}
		printfun(i+1, arr, list, n);
		list.add(arr[i]);
		printfun(i+1, arr, list, n);
		list.remove(list.size() - 1);
		
		
	}

}
