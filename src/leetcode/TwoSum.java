package leetcode;

import java.util.Scanner;

public class TwoSum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = {2,7,11,15};
		Scanner sc = new Scanner(System.in);
		int value = sc.nextInt();
		for(int i = 0; i < arr.length; i++) {
			for(int j = i; j < arr.length; j++) {
				if(arr[i]+arr[j] == value) {
					System.out.println("yes");
					break;
				}
			}
		}

	}

}
