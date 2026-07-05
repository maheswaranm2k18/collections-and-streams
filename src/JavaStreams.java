import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;
import java.util.stream.LongStream;
import java.util.stream.Stream;

public class JavaStreams {
	// https://www.javatpoint.com/java-8-stream
	public static void main(String[] args) {

		/* https://www.geeksforgeeks.org/stream-allmatch-java-examples/ */
		List<Integer> list = Arrays.asList(2, 4, 6, 7);
		List<Integer> list1 = new ArrayList<Integer>();
		System.out.println(list.stream().allMatch(a -> a % 2 == 0 ? list1.add(a) : list1.remove(a)));
		System.out.println(
				"It returns all elements of this stream which match the provided predicate. If the stream is empty then true is returned and the predicate is not evaluated.");
		System.out.println(list1);
		System.out.println(list);

		List<Integer> list2 = Arrays.asList(2, 4, 6, 7);
		boolean b1 = list2.stream().anyMatch(a -> a % 2 == 0);
		System.out.println(b1);
		List<Integer> list3 = new ArrayList<Integer>();
		System.out.println(
				"It returns any element of this stream that matches the provided predicate. If the stream is empty then false is returned and the predicate is not evaluated.");
		System.out.println(list2.stream().anyMatch(a -> a % 2 == 0 ? list3.add(a) : list3.remove(a)));
		System.out.println(list3);

		/* https://www.geeksforgeeks.org/stream-builder-java-examples/ */
		Stream.Builder<Integer> sb = Stream.builder();
		Stream<Integer> s = sb.add(1).add(2).add(3).build();
		System.out.println("It returns a builder for a Stream.");
		System.out.println(s);
		s.forEach(System.out::println);

		/*
		 * http://www.java2s.com/Tutorials/Java/java.util.stream/Stream/Stream.
		 * collect_Collector_super_T_A_R_collector_.htm
		 */
		List<Integer> list4 = Arrays.asList(2, 4, 6, 7);
		System.out.println("It return the size of the list");
		System.out.println(list4.stream().collect(Collectors.toList()));
		Long i = list4.stream().collect(Collectors.counting());
		System.out.println(i);

		// https://www.journaldev.com/32457/java-stream-collect-method-examples

		/* https://www.geeksforgeeks.org/stream-concat-java/ */
		Stream<String> stream1 = Stream.of("mahes", "ranjith");
		Stream<String> stream2 = Stream.of("ranjith", "ajay");
		System.out.println("concat method");
		Stream.concat(stream1, stream2).forEach(e -> System.out.println(e));

		DoubleStream stream3 = DoubleStream.of(12345, 67890);
		DoubleStream stream4 = DoubleStream.of(54321, 9876);
		System.out.println("DoubleStream method");
		DoubleStream.concat(stream3, stream4).forEach(e -> System.out.println(e));

		/*
		 * https://www.geeksforgeeks.org/stream-count-method-java/#:~:text=long%20count(
		 * )%20returns%20the,application%20of%20a%20combining%20operation).
		 */
		List<Integer> arrList1 = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9);
		long count = arrList1.stream().count();
		System.out.println("Normal count total value : " + count);

		List<Integer> arrList2 = Arrays.asList(1, 2, 2, 4, 5, 6, 6, 8, 8);
		count = arrList2.stream().distinct().count();
		System.out.println("Distinct count total value : " + count);

		/*
		 * https://www.geeksforgeeks.org/stream-empty-java-examples/#:~:text=Stream%
		 * 20empty()%20creates%20an%20empty%20sequential%20Stream.&text=T%20%3A%20The%
		 * 20type%20of%20stream,to%20produce%20the%20desired%20result.
		 */
		Stream<Integer> numStream = Stream.of(1, 2, 2, 4, 5, 6, 6, 9, 8);
		System.out.println(Stream.empty());
		numStream.forEach(e1 -> System.out.println(e1));

		/* https://www.geeksforgeeks.org/stream-filter-java-examples/ */
		List<Integer> arrList3 = Arrays.asList(1, 2, 2, 4, 5, 6, 6, 8, 8);
		System.out.println(
				"It returns a stream consisting of the elements of this stream that match the given predicate.");
		arrList3.stream().filter(a -> a % 2 == 0).forEach(System.out::println);

		Stream<String> stream = Stream.of("hI", "HEllo", "Bye");
		// Using Stream filter(Predicate predicate)
		// to get a stream consisting of the
		// elements having UpperCase Character
		// at index 1
		System.out.println("It will return the first index char in string");
		stream.filter(a -> Character.isUpperCase(a.charAt(1))).forEach(System.out::println);

		Stream<String> stream5 = Stream.of("hI", "HEllo", "bye");
		System.out.println("It will return the endswith value of  string");
		stream5.filter(a -> a.endsWith("o")).forEach(System.out::println);

		List<String> arrList4 = Arrays.asList("hI", "HEllo", "bye");
		System.out.println("It will return the endswith value of  string");
		arrList4.stream().filter(a -> a.endsWith("o")).forEach(System.out::println);

		/* https://www.geeksforgeeks.org/java-stream-findany-with-examples/ */

		List<String> arrList5 = Arrays.asList(null, "hI", "HEllo", "bye", null);
		Optional<List<String>> o = Optional.ofNullable(arrList5).stream().findAny();
		System.out.println(o);
		if (o.isPresent()) {
			System.out.println(o.get());
		} else {
			System.out.println("None");
		}

		List<String> arrList6 = Arrays.asList("hI", "HEllo", "bye");
		Optional<String> o1 = arrList6.stream().findAny();
		if (o1.isPresent()) {
			System.out.println(o1.get());
		} else {
			System.out.println("None");
		}

//		IntStream is = IntStream.of(1, 2, 3, 4, 5).parallel();
		IntStream is = IntStream.of(1, 2, 3, 4, 5);
		is = is.filter(a -> a % 2 == 0);
		OptionalInt o2 = is.findAny();
		System.out.println("It will return even value based on scheduling concept");
		if (o2.isPresent()) {
			System.out.println(o2.getAsInt());
		} else {
			System.out.println("None");
		}

		/* https://www.geeksforgeeks.org/stream-findfirst-java-examples/ */

		List<String> arrList7 = Arrays.asList("hI", "HEllo", "bye");
		Optional<String> o3 = arrList7.stream().findFirst();
		if (o3.isPresent()) {
			System.out.println(o3.get());
		} else {
			System.out.println("None");
		}

		IntStream is1 = IntStream.of(1, 2, 3, 4, 5).parallel();
		is1 = is1.filter(a -> a % 2 == 0);
		OptionalInt o4 = is1.findFirst();
		System.out.println("It will return even value based on scheduling concept");
		if (o4.isPresent()) {
			System.out.println(o4.getAsInt());
		} else {
			System.out.println("None");
		}

		// https://www.geeksforgeeks.org/stream-flatmap-java-examples/

		List<Integer> arrlist7 = Arrays.asList(1, 2, 3);
		List<Integer> arrlist8 = Arrays.asList(1, 2, 3);
		List<Integer> arrlist9 = Arrays.asList(1, 2, 3);

		System.out.println("FlatMap");

		List<List<Integer>> arrlist10 = Arrays.asList(arrlist7, arrlist8, arrlist9);
		System.out.println(arrlist10);

		List<Integer> arrlist11 = arrlist10.stream().flatMap(a -> a.stream()).collect(Collectors.toList());
		System.out.println(arrlist11);

		List<Integer> arrlist12 = arrlist11.stream().map(a -> a.intValue()).collect(Collectors.toList());
		System.out.println(arrlist12);

		// https://www.geeksforgeeks.org/stream-flatmaptoint-java-examples/#:~:text=extends%20IntStream%3E%20mapper)%20Where%2C,of%20parsing%20string%20to%20Integer.

		List<Integer> arrlist13 = Arrays.asList(1, 2, 3);
		System.out.println("flatMapToInt");
		arrlist13.stream().flatMapToInt(a -> IntStream.of(a)).forEach(System.out::println);

		// https://www.geeksforgeeks.org/stream-flatmaptodouble-java-examples/#:~:text=DoubleStream%20flatMapToDouble(Function%3C%3F,function%20returns%20the%20new%20stream.

		List<Integer> arrlist14 = Arrays.asList(1, 2, 3);
		System.out.println("flatMapToDouble");
		arrlist14.stream().flatMapToDouble(a -> DoubleStream.of(a)).forEach(System.out::println);

		// https://www.geeksforgeeks.org/stream-flatmaptolong-java-examples/

		List<Integer> arrlist15 = Arrays.asList(1, 2, 3);
		System.out.println("flatMapToLong");
		arrlist15.stream().flatMapToLong(a -> LongStream.of(a)).forEach(System.out::println);

		// https://www.geeksforgeeks.org/stream-foreach-method-java-examples/

		// https://www.geeksforgeeks.org/stream-foreachordered-method-java-examples/

		// https://www.geeksforgeeks.org/stream-generate-method-java/

		// https://www.deadcoderising.com/how-to-generate-a-stream-of-random-numbers-in-jav
		System.out.println("Generate the Random numbers");
		Stream.generate(new Random()::nextInt).limit(5).forEach(System.out::println);
		// Stream.generate(new Random().ints(5, 0, 10)).forEach(System.out::println);
		Random r = new Random();
		r.ints(5, 0, 10).forEach(System.out::println);
		;

		// https://www.geeksforgeeks.org/stream-limit-method-in-java/

		/* https://www.geeksforgeeks.org/stream-map-java-examples/ */
		// Map
		List<List<Integer>> arrlist16 = Arrays.asList(arrlist7, arrlist8, arrlist9);
		System.out.println(arrlist16);

//		List<List<Integer>> arrlist17 = arrlist16.stream().map(a -> a).collect(Collectors.toList());
		System.out.println("Map");
		List<Integer> arrlist17 = Arrays.asList(1, 2, 3, 4, 5);
		arrlist17.stream().map(a -> a * 2).forEach(System.out::println);

		System.out.println("Max");
//		https://www.geeksforgeeks.org/stream-max-method-java-examples/
		List<Integer> arrlist18 = Arrays.asList(-9, -18, 0, 25, 4);

		System.out.print("The maximum value is : ");
		Integer x = arrlist18.stream().max(Integer::compare).get();
		System.out.println(x);

		System.out.print("The maximum value is : ");
		x = arrlist18.stream().max(Comparator.reverseOrder()).get();
		System.out.println(x);

		System.out.print("The minimum value is : ");
		x = arrlist18.stream().min(Integer::compare).get();
		System.out.println(x);

		System.out.print("The minimum value is : ");
		x = arrlist18.stream().min(Comparator.reverseOrder()).get();
		System.out.println(x);

		List<String> arrlist19 = Arrays.asList("a", "c", "z", "x");
		String str = arrlist19.stream().max(Comparator.comparing(String::valueOf)).get();
		System.out.println("Maximum value of string : " + str);

		String[] array = { "Geeks", "for", "GeeksforGeeks", "GeeksQuiz" };
		Optional<String> mgr = Arrays.stream(array)
				.max((str1, str2) -> Character.compare(str1.charAt(str1.length() - 1), str2.charAt(str2.length() - 1)));
		System.out.println("Maximum value of string array: " + mgr);

		str = arrlist19.stream().min(Comparator.comparing(String::valueOf)).get();
		System.out.println("Minimum value of string : " + str);

		mgr = Arrays.stream(array)
				.min((str1, str2) -> Character.compare(str1.charAt(str1.length() - 1), str2.charAt(str2.length() - 1)));
		System.out.println("Minimum value of string array : " + mgr);

//        https://www.geeksforgeeks.org/stream-nonematch-method-java-examples/#:~:text=Syntax%20%3A,stream%20is%20empty%2C%20otherwise%20false.
		List<Integer> arrList20 = Arrays.asList(1, 2, 3, 4, 5);
		boolean nonematch = arrList20.stream().noneMatch(e -> e < 0);
		System.out.println(nonematch);

		List<String> arrList21 = Arrays.asList("Geeks", "for", "Geeks", "mahi", "GeeksForGeeks");
		nonematch = arrList21.stream().noneMatch(
				e -> Character.isUpperCase(e.charAt(1)) && Character.isLowerCase(e.charAt(2)) && e.charAt(0) == 'f');
		System.out.println(nonematch);

		Stream<String> stream21 = Stream.of("Geeks", "For", "Geeks", "mahi", "GeeksForGeeks");
		nonematch = stream21.noneMatch(
				e -> Character.isUpperCase(e.charAt(1)) && Character.isLowerCase(e.charAt(2)) && e.charAt(0) == 'f');
		System.out.println(nonematch);
		
		//https://www.geeksforgeeks.org/safevarargs-annotation-in-java-9-with-example/
		Varargs varargs = new Varargs();
		System.out.println("Varargs");
		List<String> arrList22 = Arrays.asList("HI", "bye", "hello");
		varargs.show(arrList22);
		
		//https://www.geeksforgeeks.org/stream-oft-values-java-examples/#:~:text=Syntax%20%3A,function%20returns%20the%20new%20stream.
		
		Stream<String> stream6 = Stream.of("HI","BYE");
		stream6.forEach(System.out::println);
		
		//https://www.geeksforgeeks.org/stream-peek-java-examples/
		System.out.println("Peek");	
        List<Integer> arrList23 = Arrays.asList(0, 2, 4, 6, 8, 10); 
        //arrList23.stream().peek(System.out::println);
        arrList23.stream().peek(System.out::println).allMatch(a -> a%2==0);
        
        //https://www.geeksforgeeks.org/stream-reduce-java-examples/
        //http://www.java2s.com/Tutorials/Java/java.util.stream/Stream/Stream.reduce_T_identity_BinaryOperator_T_accumulator_.htm
        //http://www.java2s.com/Tutorials/Java/java.util.stream/Stream/Stream.reduce_U_identity_BiFunction_U_super_T_U_accumulator_BinaryOperator_U_combiner_.htm
        System.out.println("Reduce method");
        List<String> arrList24 = Arrays.asList("a","ab","abc","abcd");
        arrList24.stream().reduce((a,b)-> a.length() > b.length() ? a:b).ifPresent(System.out::println);
        Optional<String> sss = arrList24.stream().reduce((a,b)-> a.length() > b.length() ? a:b);
        System.out.println(sss);
        arrList23 = Arrays.asList(0, 2, 4, 6, 8, 10); 
        Optional<Integer> singleValue = arrList23.stream().reduce((a,b)-> a+b);
        System.out.println(singleValue);
        
        //https://www.geeksforgeeks.org/stream-skip-method-java-examples/
        System.out.println("Skip method");
        List<String> arrList25 = Arrays.asList("a","ab","abc","abcd","abcde");
        arrList25.stream().skip(3).forEach(System.out::println);
        
        // https://www.geeksforgeeks.org/stream-sorted-in-java/
        System.out.println("Sorted method");
        List<String> arrList26 = Arrays.asList("a","ab","abcd","abc","abcde");
        arrList26.stream().sorted().forEach(System.out::println);

        System.out.println("Comparator Sorting");
        //https://www.geeksforgeeks.org/stream-sorted-comparator-comparator-method-java/
        //List<String> arrList27 = Arrays.asList("a","ab","axcd","abc","abcde");
        List<String> arrList27 = Arrays.asList("Geeks", "For", "GeeksforGeeks", "GeeksQuiz", "GFG");
        arrList27.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);
        System.out.println("Sorting based on string length");
        List<String> arrList28 = Arrays.asList("Geeks", "For", "GeeksforGeeks", "GeeksQuiz", "GFG");
        // sorting the elements of array based 
        // on their last character 
        arrList28.stream().sorted((str1, str2) 
                     -> Character.compare(str1 
                     .charAt(str1.length() - 1), 
                    str2.charAt(str2.length() - 1))) 
            .         forEach(System.out::println); 
        
        //https://www.geeksforgeeks.org/arraylist-array-conversion-java-toarray-methods/
        System.out.println("List to arrays conversion");
        List<String> arrList29 = new ArrayList();
        arrList29.add("str");
        arrList29.add("mgr");
        arrList29.add("ntr");
        String[] arr = new String[arrList29.size()];
        arr = arrList29.toArray(arr);
        for(String ax: arr) {
        	System.out.println(ax);
        }
        //https://www.programcreek.com/2014/01/convert-stream-to-array-in-java-8/
        //http://www.java2s.com/Tutorials/Java_Streams/java.util.stream/Stream/Stream_toArray_IntFunction_generator_example.htm
        Stream<String> stream7 = Stream.of( "a", "b", "c", "d");
        String[] arr1 = stream7.toArray(a -> new String[a]);
        System.out.println(Arrays.toString(arr1));
	}

}


class Varargs {
	//@SafeVarargs
	public void show(List<String>... arrList22) {
		for(List<String> a: arrList22) {
			System.out.println(a);
		}

	}
}