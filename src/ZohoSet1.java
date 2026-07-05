
public class ZohoSet1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String[][] name = {{"luke","shaw"}, {"wayne","rooney"}, {"rooney","ronaldo"}, {"shaw","rooney"}};
		String searchName = "rooney";
		int j = 1;
		String sonName = "";
		for(int i = 0; i < name.length; i++) {
			if(name[i][j] == searchName) {
				sonName = name[i][0];
			}
		}
		int count = 0;
		for(int i = 0; i < name.length; i++) {
			if(name[i][j] == sonName) {
				count++;
			}
		}
		System.out.println(name.length);
		System.out.println(count);
	}

}
