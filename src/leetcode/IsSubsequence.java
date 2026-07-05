package leetcode;

public class IsSubsequence {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(isSubsequence("abc", "ahbgdc"));
		System.out.println(isSubsequence("axc", "ahbgdc"));
		System.out.println(isSubsequence("", "ahbgdc"));

	}
	public static boolean isSubsequence(String s, String t) {
		if(s == "")
			return true;
        int count = 0;
        for(int i = 0; i < s.length(); i++) {
            int l = 0, k = s.length()-1;
            while(l < k){
                if(s.charAt(i) == t.charAt(l) || s.charAt(i) == t.charAt(k)) {
                    count++;
                }
                l++;
                k--;
            }
        }
        if(count == s.length()-1) {
        	return true;
        } else {
        	return false;
        }
    }

}
