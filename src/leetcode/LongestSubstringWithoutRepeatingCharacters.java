package leetcode;

import java.util.HashMap;

public class LongestSubstringWithoutRepeatingCharacters {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "abcabcbb";
		int length = lengthOfLongestSubstring(str);
		System.out.println(length);


	}

	private static int lengthOfLongestSubstring(String str) {
		// TODO Auto-generated method stub
		if(str.length() == 0) {
			return 0;
		}
		HashMap<Character, Integer> map = new HashMap<>();
		int max = 0;
		for(int i = 0, j = 0; i < str.length(); ++i) {
			if(map.containsKey(str.charAt(i))) {
				j = Math.max(j, map.get(str.charAt(i))+1);
			}
			map.put(str.charAt(i), i);
			max = Math.max(max, i-j+1);
		}
		return max;
	}

}
