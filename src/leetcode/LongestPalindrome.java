package leetcode;

import java.util.HashMap;

public class LongestPalindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashMap<Character, Integer> map = new HashMap<>();
		String str = "abccccdd";
		for(int i = 0; i < str.length(); i++) {
			if(map.containsKey(str.charAt(i))) {
				map.put(str.charAt(i), map.get(str.charAt(i))+1);
			} else {
				map.put(str.charAt(i), 1);
			}
		}
		
		map.entrySet().forEach(entry -> System.out.println(entry.getKey() + "   "+ entry.getValue()));
		boolean b = true;
		int sum = 0;
		for(Character obj : map.keySet()) {
			if(map.get(obj)%2 == 0) {
				System.out.println(obj + "   "+ map.get(obj));
				sum = sum + map.get(obj);
			}
			if(map.get(obj)%2 == 1 && b) {
				System.out.println(obj + "   "+ map.get(obj));
				sum = sum + map.get(obj);
				b = false;
			}
		}
		System.out.println(sum);

	}

}
