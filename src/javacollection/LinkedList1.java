package javacollection;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;


public class LinkedList1 {

	public static void main (String[] args) {

		List<Integer> list = new LinkedList<>();
		list.add(1);
		list.add(2);
		list.add(1);
		list.add(3);
		System.out.println("Linkedlist Normal add method");
		list.forEach(i -> System.out.print(i+", "));
		System.out.println();

		List<Integer> list1 = new LinkedList<>(Arrays.asList(1,2,1,3,4));
		System.out.println("Linkedlist Arrays.asList method");
		list1.forEach(i -> System.out.print(i+", "));
		System.out.println();

		List<Integer> list2 = new LinkedList<>(Arrays.asList(11,22,12,32,43));
		List<Integer> list3 = new LinkedList<>(list2);
		System.out.println("Linkedlist Addall elements list to anotherList method");
		list3.forEach(i -> System.out.print(i+", "));
		System.out.println();

		List<Integer> list4 = new LinkedList<>(Arrays.asList(11,22,12,32,43));
		List<Integer> list5 = new LinkedList<>();
		list5.addAll(list4);
		System.out.println("Linkedlist Addall method");
		list5.forEach(i -> System.out.print(i+", "));
		System.out.println();

		//It will replace addLast method
		List<Integer> list6 = new LinkedList<>(Arrays.asList(11,22,33,44,55));
		list6.add(5, 66);
		System.out.println("Index based element add method");
		System.out.print(list6);
		System.out.println();

		//It will replace addFirst method
		List<Integer> list7 = new LinkedList<>(Arrays.asList(11,22,33,44,55));
		list7.add(0,00);
		System.out.println("Index based element add method");
		System.out.println(list7);
		//In Normal add newly added element add at last position
		list7.add(3);
		System.out.println("Normal add : "+list7);
		List<Integer> list8 = new LinkedList<>(Arrays.asList(11,22,33,44,55));
		List<Integer> list9 = new LinkedList<>(Arrays.asList(1,2,3,4,5));
		list8.addAll(0, list9);
		System.out.println("Index based element Addall method");
		System.out.println(list8);

		List<Integer> list10 = new LinkedList<>(Arrays.asList(11,22,33,44,55));
		list10.clear();
		System.out.println("Clear method");
		System.out.println(list10);

		//It will return boolean, whether the element is present or not?
		List<Integer> list11 = new LinkedList<>(Arrays.asList(11,22,33,44,55));
		System.out.println("Contains method");
		System.out.println(list11.contains(11));

		List<Integer> list12 = new LinkedList<>(Arrays.asList(11,22,33,44,55));
		Iterator<Integer> it = list12.listIterator(2);

		while(it.hasNext()) {
			int i = it.next();
			System.out.println("List iterator "+i);
		}

		Iterator<Integer> it1 = ((LinkedList<Integer>)list12).descendingIterator();

		while(it1.hasNext()) {
			int i = it1.next();
			System.out.println("Descending iterator "+i);
		}

		LinkedList<Integer> list13 = new LinkedList<>(Arrays.asList(11,22,33,44,55));
		System.out.println("First element in list"+list13.element());

		LinkedList<Integer> list14 = new LinkedList<>(Arrays.asList(11,22,33,44,55));
		Iterator<Integer> it2 = list14.descendingIterator();
		while(it2.hasNext()) {
			int i = it2.next();
			System.out.println("Descending iterator "+i);
		}

		LinkedList<Integer> list15 = new LinkedList<>(Arrays.asList(11,22,33,44,55));
		list15.addFirst(0);
		list15.addLast(0);
		//priority last index
		System.out.println("Add first and last method "+list15);
		System.out.println("last index print when same element present in list : "+list15.lastIndexOf(0));
		//priority first index
		System.out.println("index print when element present in list "+list15.indexOf(0));

		LinkedList<Integer> list16 = new LinkedList<>(Arrays.asList(11,22,33,44,55));
		System.out.println("Print list element based on index "+list16.get(2));
		System.out.println("Print list first element "+list16.getFirst());
		System.out.println("Print list last element "+list16.getLast());

		//offer methods
		LinkedList<Integer> list17 = new LinkedList<>(Arrays.asList(11,22,33,44,55,11,55));
		list17.offer(0);          //here element will be add at last.
		list17.offerFirst(0);
		list17.offerLast(11);
		System.out.println("Offer Methods "+list17);

		LinkedList<Integer> list18 = new LinkedList<>(Arrays.asList(11,22,33,44,55,11,55));
		System.out.println("Peek retrive the element " +list18.peek());
		LinkedList<Integer> list19 = new LinkedList<>(Arrays.asList(11,22,33,44,55,11,55));
		System.out.println("Peek retrive the 1st element " +list19.peekFirst());
		LinkedList<Integer> list20 = new LinkedList<>(Arrays.asList(11,22,33,44,55,11,55));
		System.out.println("Peek retrive the last element " +list20.peekLast());

		LinkedList<Integer> list21 = new LinkedList<>(Arrays.asList(11,22,33,44,55,11,55));
		list21.poll();
		System.out.println("Poll delete the 1st element " +list21);

		LinkedList<Integer> list22 = new LinkedList<>(Arrays.asList(22,11,33,44,55,11,55));
		list22.pollFirst();
		System.out.println("Poll delete the 1st element "  +list22);


		LinkedList<Integer> list23 = new LinkedList<>(Arrays.asList(11,22,33,44,55,11,55));
		list23.pollLast();
		System.out.println("Poll delete the last element "  +list23);

		LinkedList<Integer> list24 = new LinkedList<>(Arrays.asList(11,22,33,44,55,11,55));
		list24.pop();
		System.out.println("Pop delete the 1st element "  +list24);

		LinkedList<Integer> list25 = new LinkedList<>(Arrays.asList(11,22,33,44,55,11,55));
		list25.push(111);
		System.out.println("Push insert the 1st element "  +list25);

		LinkedList<Integer> list26 = new LinkedList<>(Arrays.asList(11,22,33,44,55,11,55));
		list26.remove();
		System.out.println("Remove the 1st element "  +list26);

		LinkedList<Integer> list27 = new LinkedList<>(Arrays.asList(11,22,33,44,55,11,55));
		list27.remove(5);
		System.out.println("Remove the index element "  +list27);

		/* removeFirst() this method will remove first element */
		LinkedList<Integer> list28 = new LinkedList<>(Arrays.asList(11,22,33,44,55,11,55));
		System.out.println("Before removeFirst() performance : "+list28);
		list28.removeFirst();
		System.out.println("After removeFirst() performance : "+list28);

		/* removeLast() this method will remove last element */ 
		LinkedList<Integer> list29 = new LinkedList<>(Arrays.asList(11,22,33,44,55,11,55));
		System.out.println("Before removeLast() performance : "+list29);
		list29.removeLast();
		System.out.println("After removeLast() performance : "+list29);

		/* removeFirstOccurrence() this method will remove first occurence of element */
		LinkedList<Integer> list30 = new LinkedList<>(Arrays.asList(11,22,33,44,55,11,55));
		System.out.println("Before removeFirstOccurrence() performance : "+list30);
		list30.removeFirstOccurrence(55);
		System.out.println("After removeFirstOccurrence() performance : "+list30);

		/* removeLastOccurrence() this method will remove last occurence of element */
		LinkedList<Integer> list31 = new LinkedList<>(Arrays.asList(11,22,33,44,55,11,55));
		System.out.println("Before removeLastOccurrence() performance : "+list31);
		list31.removeLastOccurrence(11);
		System.out.println("After removeLastOccurrence() performance : "+list31);


		/* set() method will replace the value */
		LinkedList<Integer> list32 = new LinkedList<>(Arrays.asList(11,22,33,44,55,11,55));
		System.out.println("Before set() performance : "+list32);
		list32.set(2, 222);
		System.out.println("After set() performance : "+list32);

		/* Convert List to array */
		LinkedList<Integer> list33 = new LinkedList<>(Arrays.asList(11,22,33,44,55,11,55));
		Integer[] a = new Integer [list33.size()];
		a = list33.toArray(a); // avoid datatype mismatch we send argument a
		for(int i = 0; i < a.length; i++) {
			System.out.println(a[i]);
		}

		/* Converting array to list */
		List<Object> list34 = new LinkedList<>();
		list34 = Arrays.asList(a);
		System.out.println(list34);
	}
}