package javacollection;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.SortedSet;
import java.util.TreeSet;

public class Treeset1 extends CloneNotSupportedException {

	public static void main(String[] args) throws CloneNotSupportedException {
		TreeSet<Integer> ts = new TreeSet<>();
		ts.add(11);
		ts.add(9);
		ts.add(15);
		ts.add(7);
		System.out.println(ts);
		
		TreeSet<Integer> ts1 = new TreeSet<>(Arrays.asList(2,5,1,7,8));
		System.out.println(ts1);
		Comparator<Integer> comp = (Comparator<Integer>) ts1.comparator();
		System.out.println(comp);
		
		TreeSet<Integer> ts2 = new TreeSet<>(new Mycomparator());
		ts2.add(3);
		ts2.add(5);
		ts2.add(1);
		System.out.println(ts2);

		TreeSet<Integer> ts3 = new TreeSet<>(Arrays.asList(2,5,1,7,8));
		TreeSet<Integer> ts4 = new TreeSet<>(ts3);
		System.out.println("Ascending order treeset "+ts4);
		
		/* Return the greater then equal to value */
		TreeSet<Integer> ts5 = new TreeSet<>(Arrays.asList(2,5,1,9));
		System.out.println("Ceiling "+ts5.ceiling(7));
		
		/* Return the lesser then equal to value */
		TreeSet<Integer> ts6 = new TreeSet<>(Arrays.asList(2,5,1,9,7));
		System.out.println("floor "+ts6.floor(6));

		TreeSet<Integer> ts7 = new TreeSet<>(Arrays.asList(2,5,1,9,7,7));
		Iterator<Integer> it = ts7.descendingIterator();
		while(it.hasNext()) {
			int i = it.next();
			System.out.println("Descending order "+i);
		}

		TreeSet<Integer> ts8 = new TreeSet<>(Arrays.asList(2,5,1,9,7));
		NavigableSet<Integer> ts9 = ts8.descendingSet();
		System.out.println("Reverse order "+ts9);
		
		/* Return the set with less than num*/
		SortedSet<Integer> ts10 = new TreeSet<>(Arrays.asList(2,5,1,9,7));
		System.out.println("It will return set with less than given num"+ts10.headSet(7));
		
		/* Return the set with less than or equal num*/
		NavigableSet<Integer> ts11 = new TreeSet<>(Arrays.asList(2,5,1,9,7));
		System.out.println("It will return set with less than or equal given num"+ts11.headSet(7,true));

		/* Return the closest greater num*/
		TreeSet<Integer> ts12 = new TreeSet<>(Arrays.asList(2,5,1,7));
		System.out.println("It will return closest greater element "+ts12.higher(7));
		
		/* Return the closest lesser num*/
		TreeSet<Integer> ts13 = new TreeSet<>(Arrays.asList(2,5,1,7));
		System.out.println("It will return closest smaller element "+ts13.lower(7));
		
		TreeSet<Integer> ts14 = new TreeSet<>(Arrays.asList(2,5,1,9,7));
		Iterator<Integer> it1 = ts14.iterator();
		while(it1.hasNext()) {
			int i = it1.next();
			System.out.println("iterator"+ i);
		}
		
		TreeSet<Integer> ts15= new TreeSet<>(Arrays.asList(2,5,1,9,7));
		System.out.println("It will return smaller element "+ts15.pollFirst());

		TreeSet<Integer> ts16 = new TreeSet<>(Arrays.asList(2,5,1,9,7));
		System.out.println("It will return greater element "+ts16.pollLast());
		
		TreeSet<Integer> ts17 = new TreeSet<>(Arrays.asList(2,5,1,9,7));
		NavigableSet<Integer> ns = ts17.subSet(2, true, 7, false);
		System.out.println("It will return the range between numbers "+ns);
		
		TreeSet<Integer> ts18 = new TreeSet<>(Arrays.asList(2,5,1,9,7));
		SortedSet<Integer> ss = ts18.subSet(2, 7);
		System.out.println("It will return the range between numbers without last number "+ss);

		TreeSet<Integer> ts19 = new TreeSet<>(Arrays.asList(2,5,1,9,7));
		SortedSet<Integer> ss1 = ts19.tailSet(2);
		System.out.println("It returns a set of elements that are greater than or equal to the specified element" +ss1);
		
		TreeSet<Integer> ts20 = new TreeSet<>(Arrays.asList(2,5,1,9,7));
		NavigableSet<Integer> ns1 = ts20.tailSet(2, false);
		System.out.println("It returns a set of elements that are greater than or equal to (if, inclusive is true) the specified element" +ns1);
		
		ABC obj =new ABC();
		obj.i=10;
		System.out.println(obj);
		ABC obj1 = (ABC) obj.clone();
		obj1.i=15;
		System.out.println(obj1);
		
		
	}

}

class Mycomparator implements Comparator<Integer> {
	
	public int compare(Integer i1, Integer i2 ) {
		Integer i3,i4;
		i3=i1;
		i4=i2;
		return i3.compareTo(i4);
		
	}
}

class ABC implements Cloneable {
	int i;
	public Object clone() throws CloneNotSupportedException {
		return super.clone();
	}
	@Override
	public String toString() {
		return "A [i=" + i + "]";
	}
	public ABC() {
		System.out.println("Instance created");
	}
	
}
