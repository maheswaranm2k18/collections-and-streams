package javacollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

class ArrayList1 {
	public static void main(String[] args) {

		//Note : array list default capacity 10
		//increase 50%
		//Internal working array : https://www.geeksforgeeks.org/internal-working-of-arraylist-in-java/
		List<Integer> list = new ArrayList();
		list.add(1);
		list.add(2);
		list.add(3);
		list.forEach(i -> System.out.println("Normal List add "+i));

		Collection<Integer>  arrlist = new ArrayList<> ();

		arrlist.add(1);
		arrlist.add(2);
		arrlist.add(3);
		arrlist.add(4);
		arrlist.add(5);


		ArrayList<Integer> anotherList = new ArrayList<>(arrlist);
		System.out.println("Add list into anotherlist"+anotherList);

		ArrayList<Integer> anotherList1 = new ArrayList<>(Arrays.asList(1,11,2,22,3,33));
		System.out.println("List add "+anotherList1);

		//suppose exceed the intial capacity array size..It will automatically increase the size (inbuild operation)
		List<Integer> list1 = new ArrayList<Integer>(1); //here 1 is size
		System.out.println("Before List size "+list1.size());
		list1.add(1);
		list1.add(1);
		list1.add(1);

		//((ArrayList) list1).ensureCapacity(15);
		System.out.println("List size "+list1.size());

		System.out.println(list1);

		//index order must follow //if you are missed the index value between the range---> Indexoutofbound exception(3,1)
		List<Integer> list2 = new ArrayList();
		list2.add(0,5);
		list2.add(1,1);
		list2.add(2,1);
		System.out.println("Index based add element"+list2);

		ArrayList<Integer> arrlist1 = new ArrayList<>(Arrays.asList(1,11,2,22,3,33));
		List<Integer> list3= new ArrayList();
		list3.addAll(arrlist1);
		System.out.println("Add all elements from 1 list to another"+list3);

		ArrayList<Integer> arrlist2 = new ArrayList<>(Arrays.asList(1,11,2,22,3,33));
		ArrayList<Integer> arrlist3 = new ArrayList<>(Arrays.asList(1,11,22));
		arrlist2.addAll(1, arrlist3);
		System.out.println("Index based list addall"+arrlist2);

		ArrayList<Integer> arrlist4 = new ArrayList<>(Arrays.asList(1,11,2));
		arrlist4.clear();
		System.out.println("clear the list"+arrlist4);

		ArrayList<Integer> arrlist5 = new ArrayList<>(Arrays.asList(1,11,2,111));
		int a =arrlist5.get(3);
		System.out.println("Index based get element"+a);

		ArrayList<Integer> arrlist6 = new ArrayList<>(Arrays.asList(1,11,2,111));
		if(arrlist6.isEmpty()) {
			System.out.println("Empty List");
		} else {
			System.out.println("Element present");
		}

		ArrayList<Integer> arrlist7 = new ArrayList<>(Arrays.asList(1,11,2,111));
		Iterator<Integer> iterator = arrlist7.iterator();
		while(iterator.hasNext()) {
			int i =iterator.next();
			System.out.println("Iterator "+ i);
		}

		List<Integer> list4 = new ArrayList<>(Arrays.asList(11,22,33,44,55));
		ListIterator<Integer> iterator1 = list4.listIterator(2);
		while(iterator1.hasNext()) {
			int i =iterator1.next();
			System.out.println("Index based list iterator" +i);
		}
	}
}