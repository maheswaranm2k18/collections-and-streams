
public class StringReversePgm {
	public static void main(String args[]) {
		String str = " hi hello";
		int i = 0;
		int j = str.length()-1;
		char[] arr = str.toCharArray();
		while(i < j) {
			if(arr[i] == ' ') {
				i++;
//				continue;
			}
			else if(arr[i] == ' ') {
				j--;
//				continue;
			}
			else 
			{
				char temp = arr[i];
				arr[i] = arr[j];
				arr[j] = temp;
				i++;
				j--;
			}
		}
		System.out.print(String.valueOf(arr));
	}
}
