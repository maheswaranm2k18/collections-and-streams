package leetcode;

public class ReverseEachWordsInSentence {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "hi hi hi r";
		String word = reverseWords(str);
		System.out.println(word);
		
//		String[] strarr = str.split(" ");
//		for(int i = 0; i < strarr.length; i++)
//		{
//			char[] chararr = strarr[i].toCharArray();
//			for(int j = chararr.length-1; j >= 0; j--) {
//				System.out.print(chararr[j]);
//			}
//			System.out.print(" ");
//		}
		

	}
    public static String reverseWords(String s) {
        char[] c = s.toCharArray();
        int i = 0, j = 0;
        for (;j<c.length;j++) {
            if (c[j] == ' ') {
                reverseWord(c, i, j-1);
                i = j+1;
            } 
        }
        reverseWord(c, i, j-1);
        return new String(c);
    }
    
    private static void reverseWord(char[] c, int i, int j) {
        while (i < j) {
            char temp = c[i];
            c[i++] = c[j];
            c[j--] = temp;
        }
    }
}
