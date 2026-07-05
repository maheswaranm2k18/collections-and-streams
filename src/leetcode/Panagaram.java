package leetcode;

import java.util.HashMap;

public class Panagaram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "leetcode";
//				"the quick BRown fox jumps over a lAzy dog";
		if(str.length() == 0) {
			System.out.println("String is empty");
		}
		str = str.toLowerCase().trim();
		HashMap<Character, Integer> map = new HashMap<>();
		for(int i = 0; i < str.length(); ++i) {
			if(str.charAt(i) != ' ') {
			if(map.containsKey(str.charAt(i))) {
				map.put(str.charAt(i), map.get(str.charAt(i))+1);
			} else {
				map.put(str.charAt(i), 1);
			}
		}
		}
		map.entrySet().forEach(entry -> System.out.println(entry.getKey() + "   "+ entry.getValue()));
		if(map.keySet().size() == 26) {
			System.out.println("Panagram");
		} else {
			System.out.println("Not panagram");
		}
	}

}
