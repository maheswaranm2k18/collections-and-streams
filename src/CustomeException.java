
public class CustomeException {
	public static void main(String args[]) {
		int i = 0;
		i = 0;
		int j = 1;
		try {
			if(i%j == 0) {
				throw new MahesException("I am Zero");
			}
		} catch(MahesException e) {
			System.out.println("I am Hero");
		}
	}
}

//class MahesException {
//	
//}