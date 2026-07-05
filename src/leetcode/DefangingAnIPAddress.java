package leetcode;

public class DefangingAnIPAddress {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "192.23.56.1";
		String strIp = str.replace(".", "[.]");
		System.out.println(strIp);

	}

}
