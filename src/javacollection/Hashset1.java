package javacollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

public class Hashset1 extends CloneNotSupportedException {

	private static final int Integer = 0;

	public static void main(String[] args) throws CloneNotSupportedException {
		// TODO Auto-generated method stub
		HashSet<Integer> hashSet = new HashSet<>(Arrays.asList(1, 2, 3, 4, 5, 1));
		System.out.println("Hashset values " + hashSet);

		HashSet<Integer> hashSet1 = new HashSet(10);
		hashSet1.add(11);
		hashSet1.add(22);
		hashSet1.add(11);
		hashSet1.add(33);
		hashSet1.add(3);
		System.out.println("Hashset values " + hashSet1);

		//it will create hashset based on initial capacity and load factor
		HashSet<Integer> hashSet2 = new HashSet(10, 1);
		hashSet2.add(11);
		hashSet2.add(22);
		hashSet2.add(44);
		hashSet2.add(33);
		System.out.println("Hashset values " + hashSet2);

		HashSet<Integer> hashSet3 = new HashSet<>(Arrays.asList(1, 2, 3, 4, 5, 1));
		System.out.println("Contains method " + hashSet3.contains(111));

		//It will remove based on value
		HashSet<Integer> hashSet4 = new HashSet<>(Arrays.asList(1, 2, 3, 4, 5));
		hashSet4.remove(2);
		System.out.println("Remove method " + hashSet4);

		HashSet<Integer> hashSet5 = new HashSet<>(Arrays.asList(1, 2, 3, 4, 5, 1));
		Iterator<Integer> it = hashSet5.iterator();
		while (it.hasNext()) {
			int a = it.next();
			System.out.println("Iterator value " + a);
		}
		
		Test obj = new Test();
		List<Integer> list = new ArrayList<>(Arrays.asList(1,2,3,4,11,22));
		List<Integer> i =obj.show(list);
		System.out.println(i);
		List<Integer> list1 = new ArrayList<>(Arrays.asList(1,2,3,4,11,22,33));
		List<Integer> ii =obj.show(list1);
		System.out.println(ii);
		Test obj1 = (Test) obj.clone();
		System.out.println(obj1.toString());
	}

}

class Test implements Cloneable {
	public List<Integer> show(List<Integer> list) {
		list.add(11);
		return list;
	}
	
	public Object clone() throws CloneNotSupportedException {
		return super.clone();
	}

}
