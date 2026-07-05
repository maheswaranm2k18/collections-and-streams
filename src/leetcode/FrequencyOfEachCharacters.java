package leetcode;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class FrequencyOfEachCharacters {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "abcabcbb";
		if(str.length() == 0) {
			System.out.println("String is empty");
		}
		HashMap<Character, Integer> map = new HashMap<>();
		for(int i = 0; i < str.length(); ++i) {
			if(map.containsKey(str.charAt(i))) {
				map.put(str.charAt(i), map.get(str.charAt(i))+1);
			} else {
				map.put(str.charAt(i), 1);
			}
		}
		map.entrySet().forEach(entry -> System.out.println(entry.getKey() + "   "+ entry.getValue()));
	}

}
