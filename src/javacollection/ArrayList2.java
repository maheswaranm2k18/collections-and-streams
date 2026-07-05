package javacollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;
import java.util.function.UnaryOperator;

public class ArrayList2 {

	public static void main(String[] args) {
		// It returns the Index based on the given values
		List list = new ArrayList<>(Arrays.asList(1, 1, 11, 3, 2, 3));
		//		It will print last occurence of given element
		System.out.println("Last Index print based on the given element " + list.lastIndexOf(3));
		//		It will print 1st occurence of the given element
		System.out.println("First Index print based on the given element " + list.indexOf(1));

		Predicate<Integer> pr = a -> a % 2 == 0;
		//		Predicate<Integer> pr = a -> a == a;
		list.removeIf(pr);
		System.out.println("Remove If based on predicate filter " + list);

		List list1 = new ArrayList<>(Arrays.asList(1, 1, 3, 3, 5, 2));
		list1.subList(1, 4).clear(); // [1,3,3] 1<=index<4
		System.out.println(list1);

		List list2 = new ArrayList<>(Arrays.asList(1, 1, 3, 3, 5, 2));
//		list2.replaceAll(new Op());
		System.out.println(list2);

		// retainAll method will print the common values
		List list3 = new ArrayList<>(Arrays.asList(1, 1, 3, 2, 4, 1));
		list3.retainAll(list2);
		System.out.println("retainAll: "+list3);

		List com1 = new ArrayList<>(Arrays.asList(1, 1, 3, 2, 4, 1));
		List com2 = new ArrayList<>(Arrays.asList(1, 1, 1, 1, 1, 1));
		List com3 = new ArrayList<>();
		for (int i = 0; i < com1.size(); i++) {
			if (com1.get(i) == com2.get(i)) {
				com3.add(com1.get(i));
			}
		}
		System.out.println("Retain method: " + com3);

		// it will override the old value
		List<Integer> list4 = new ArrayList<>(Arrays.asList(1, 1, 3, 1));
//				list4.set(2, 222);
//				System.out.println(list4);

		int index = 2;
		int value = 222;
		//		for(int i = 0; i < list4.size(); i++) {
		//			if(index == i) {
		//				list4.remove(index);
		//				list4.add(index, value);
		//				break;
		//			}
		//		}
		for (int a : list4) {
			if (index == a) {
				list4.add(list4.get(index), value);
				list4.remove(list4.get(index));
			}
		}
		System.out.println(list4);

		List<Integer> list5 = new ArrayList<>(Arrays.asList(1, 1, 3, 1, 7, 5, 9, 44, 33));
		//		Collections.sort(list5);
		//		System.out.println(list5);
		//Bubble sort algorithm
		for (int i = 0; i < list5.size(); i++) {
			for (int j = i + 1; j < list5.size(); j++) {
				int a = list5.get(i);
				int b = list5.get(j);
				if (a > b) {
					int temp = a;
					list5.set(i, b);
					list5.set(j, temp);
				}
			}
		}
		list5.forEach(i -> System.out.print(i + ", "));
	}

}

class Op implements UnaryOperator<Integer> {
	@Override
	public Integer apply(Integer t) {
		// TODO Auto-generated method stub
		t = 1;
		return t;
	}
}
