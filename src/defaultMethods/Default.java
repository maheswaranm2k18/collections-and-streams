package defaultMethods;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Default {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<String> nameList = Arrays.asList("Adam", "Mike", "Alex", "Ram", "Babu");

//		prior java-8
		Collections.sort(nameList);

		nameList.sort(Comparator.naturalOrder()); //It sort name based on ASCENDING Order
		System.out.println(nameList);

		nameList.sort(Comparator.reverseOrder()); //It sort name based on DESCENDING Order
		System.out.println(nameList);

	}

}
