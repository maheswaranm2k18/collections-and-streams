package leetcode;

public class StringAddition {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s1 = "12";
		String s2 = "12";
//		int sum = 0;
//		int result = 0;
//		int carry = 0;
//		for(int i = 0; i < s1.length(); i++) {
//			for(int j = 0; j < s2.length(); j++) {
//				sum = (s1.charAt(i) - '0') * (s2.charAt(j) - '0') + carry;
//				result = sum % 10;
//				carry = sum / 10;
//			}
//		}
		String str1 = "456";
		String str2 = "77";
		int sum = 0;
		int carry = 0;
		StringBuilder result1 = new StringBuilder();
		int result = 0;
		int i = str1.length() - 1;
		int j = str2.length() - 1;
		while(i >= 0 && j >= 0) {
			sum = (str1.charAt(i) - '0') + (str2.charAt(j) - '0') + carry;
			result1.append(sum % 10);
			result = result * 10 + (sum % 10);
			carry = sum / 10;
			i--;
			j--;
		}
		while(i >= 0) {
			sum = str1.charAt(i) - '0' + carry;
			result1.append(sum % 10);
			result = result * 10 + (sum % 10);
			carry = sum / 10;
			i--;
		}
		while(j >= 0) {
			sum = str2.charAt(j) - '0' + carry;
			result1.append(sum % 10);
			result = result * 10 + (sum % 10);
			carry = sum / 10;
			j--;
		}
		if(carry > 0) {
			result = result * 10 + carry;
			result1.append(carry);
		}
		System.out.println(result);
		System.out.println(result1.reverse());
	}

}
