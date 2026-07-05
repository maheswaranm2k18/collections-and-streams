package leetcode;

public class ReverseInteger {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a = -123;
		int sum = 0;
		int rem = 0;
		while(a != 0) {
			rem = a % 10;
			sum = sum*10 + rem;
			a = a/10;
		}
		System.out.println(sum);

	}

}
