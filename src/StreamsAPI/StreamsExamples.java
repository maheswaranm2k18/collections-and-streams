package StreamsAPI;

import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Collectors;


import consumerInterface.Student;
import consumerInterface.StudentDataBase;

public class StreamsExamples {
	
	public static List<String> nameList() {
		List<String> nameList = StudentDataBase.getAllStudents().stream() //return Stream<Student>
				.map(Student::getName) //return Stream<String>
				.collect(Collectors.toList());
		return nameList;
	}
	
	public static Set<String> nameSet() {
		Set<String> nameList = StudentDataBase.getAllStudents().stream() //return Stream<Student>
				.map(Student::getName) //return Stream<String>
				.collect(Collectors.toSet());
		return nameList;
	}
	
	public static Set<String> nameSetMap() {
		Set<String> nameList = StudentDataBase.getAllStudents().stream() //return Stream<Student>
				.map(Student::getName) //return Stream<String>
				.map(String::toUpperCase) //perform operation
				.collect(Collectors.toSet());
		return nameList;
	}
	
//	flatMap() impletation
	public static List<String> nameListMap() {
		List<String> nameList = StudentDataBase.getAllStudents().stream() //return Stream<Student>
				.map(Student::getActiviteList) //return Stream<List<String>>
				.flatMap(List::stream) //return Stream<String>
				.collect(Collectors.toList());
		return nameList;
	}
	
	public static List<String> nameListMap1() {
		List<String> nameList = StudentDataBase.getAllStudents().stream() //return Stream<Student>
				.map(Student::getActiviteList) //return Stream<List<String>>
				.flatMap(List::stream) //return Stream<String>
				.map(String::toUpperCase)
				.filter(name -> name.length() > 5)
				.collect(Collectors.toList());
		return nameList;
	}
	
//	distinct() method will retun non duplicate stream of elements
	public static List<String> nameListdistinct() {
		List<String> nameList = StudentDataBase.getAllStudents().stream() //return Stream<Student>
				.map(Student::getActiviteList) //return Stream<List<String>>
				.flatMap(List::stream) //return Stream<String>
				.distinct() //return Stream<String> without duplicate
				.collect(Collectors.toList());
		return nameList;
	}
	
//	sorted() method will sorted the stream of element
	public static List<String> nameListSorted() {
		List<String> nameList = StudentDataBase.getAllStudents().stream() //return Stream<Student>
				.map(Student::getActiviteList) //return Stream<List<String>>
				.flatMap(List::stream) //return Stream<String>
				.distinct() //return Stream<String> without duplicate
				.sorted()
				.collect(Collectors.toList());
		return nameList;
	}
	
//	count() method will retun total no of values present in the streams
	public static Long nameListCount() {
		long nameList = StudentDataBase.getAllStudents().stream() //return Stream<Student>
				.map(Student::getActiviteList) //return Stream<List<String>>
				.flatMap(List::stream) //return Stream<String>
				.distinct() //return Stream<String> without duplicate
				.count();
		return nameList;
	}
	
//	custom sort is used to sort based on customer condition
	public static List<Student> customSort() {
		List<Student> nameList = StudentDataBase.getAllStudents().stream() //return Stream<Student>
				.sorted(Comparator.comparing(Student::getName))
				.collect(Collectors.toList());
		return nameList;
	}
	
	public static List<Student> filterList() {
		List<Student> nameList = StudentDataBase.getAllStudents().stream() //return Stream<Student>
				.filter(student -> student.getGender().equals("female"))
				.collect(Collectors.toList());
		return nameList;
	}
	
	public static Optional<Student> studentHighestGpa() {
		return StudentDataBase.getAllStudents().stream()
				.reduce((s1,s2) -> {
					if(s1.getGpa() > s2.getGpa()) {
						return s1;
					} else {
						return s2;
					}
				});
	}
	
	public static Optional<Student> studentHighestGpaWith() {
		return StudentDataBase.getAllStudents().stream()
				.reduce((s1,s2) -> s1.getGpa() > s2.getGpa() ? s1 : s2);
	}
	
	public static int noteBookCount() {
		return StudentDataBase.getAllStudents().stream()
				.map(Student::getNoteBook)
				.reduce(0,(a,b) -> a+b);
		
	}
	
	public static Optional<Integer> noteBookCounts() {
		return StudentDataBase.getAllStudents().stream()
				.map(Student::getNoteBook)
				.reduce((a,b) -> a+b);
		
	}
	
	public static Optional<Integer> noteBookCountss() {
		return StudentDataBase.getAllStudents().stream()
				.map(Student::getNoteBook)
				.reduce(Integer::sum);
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//		To be perform add a Name and Activite list in a map
		
		Map<String, List<String>> studentDataMap = StudentDataBase
				.getAllStudents()
				.stream()
				.collect(Collectors.toMap(Student::getName, Student::getActiviteList));
		System.out.println(studentDataMap);
		
//		To be perform add a Name and Activite list in a map based on some logic
		Map<String, List<String>> studentDataMap1 = StudentDataBase
				.getAllStudents()
				.stream()
				.filter(student -> student.getGradeLevel() >= 3)
				.collect(Collectors.toMap(Student::getName, Student::getActiviteList));
		System.out.println(studentDataMap1);
		
//		To be perform add a Name and Activite list in a map based on Predicate function
		Predicate<Student> gradeLevelPredicate = student -> student.getGradeLevel() >= 3;
		Predicate<Student> gpaLevelPredicate = student -> student.getGpa() > 3.9;
		Map<String, List<String>> studentDataMap2 = StudentDataBase
				.getAllStudents()
				.stream()
				.filter(gradeLevelPredicate)
				.filter(gpaLevelPredicate)
				.collect(Collectors.toMap(Student::getName, Student::getActiviteList));
		System.out.println("studentDataMap2"+studentDataMap2);
		
//		To use peek() identify or debug a stream this method will accept only Consumer or peek() input is Consumer
		Map<String, List<String>> studentDataMap3 = StudentDataBase
				.getAllStudents()
				.stream()
				.peek(student -> System.out.println(student))
				.filter(gradeLevelPredicate)
				.peek(student -> System.out.println("After apply 1st filter : "+student))
				.filter(gpaLevelPredicate)
				.peek(student -> System.out.println("After apply 2nd filter : "+student))
				.collect(Collectors.toMap(Student::getName, Student::getActiviteList));
		System.out.println(studentDataMap3);
		
		System.out.println(nameList());
		System.out.println(nameSet());
		System.out.println(nameSetMap());
		System.out.println(nameListMap());
		System.out.println(nameListMap1());
		System.out.println(nameListdistinct());
		System.out.println(nameListCount());
		System.out.println(nameListSorted());
		System.out.println(customSort());
		System.out.println(filterList());
		
		List<Integer> integers = Arrays.asList(1,3,5,7);
		System.out.println(integers.stream().reduce(1, (a,b) -> a*b));
		System.out.println(integers.stream().reduce((a,b) -> a*b));
		int result = integers.stream().reduce(1, (a,b) -> a*b);
		System.out.println(result);
		Optional<Integer> result1 = integers.stream().reduce((a,b) -> a*b);
		System.out.println(result1.isPresent());
		System.out.println(result1.get());
		
		Optional<Student> studentData = studentHighestGpa();
		if(studentData.isPresent()) {
			System.out.println(studentData.get());
		}
		
		Optional<Student> studentDatas = studentHighestGpaWith();
		if(studentDatas.isPresent()) {
			System.out.println(studentDatas.get());
		}
		System.out.println(noteBookCount());
		System.out.println(noteBookCounts().get());
		System.out.println(noteBookCountss().get());
		
		Map<String, List<Student>> studentDataGroupMap = StudentDataBase.getAllStudents().stream()
		.collect(Collectors.groupingBy(Student::getGender));
		System.out.println(studentDataGroupMap);
		
		Map<Integer, List<Employee>> employeeDataGroupMap = EmployeeDataBase.getListData().stream()
		.filter(employee -> employee.getEmpID() % 2 == 0)
		.collect(Collectors.groupingBy(Employee::getDeptID));
		System.out.println(employeeDataGroupMap);
		
		Map<Integer, Long> employeeDataGroupTwoMap = EmployeeDataBase.getListData().stream()
				.filter(employee -> employee.getEmpID() % 2 == 0)
				.collect(Collectors.groupingBy(Employee::getDeptID, Collectors.counting()));
		System.out.println(employeeDataGroupTwoMap);
		
		Map<String, List<Student>> studentDataGroupMap1 = StudentDataBase.getAllStudents().stream()
				.collect(Collectors.groupingBy(student -> student.getGpa() >= 3.9 ? "OUTSTANDING" : "NORMAL"));
				System.out.println(studentDataGroupMap1);
				
		Map<Integer, Map<String,List<Student>>> studentDataGroupTwoMap = StudentDataBase.getAllStudents().stream()
		.collect(Collectors.groupingBy(Student::getGradeLevel, Collectors.groupingBy(student -> student.getGpa() >= 3.8 ? "OUTSTANDING" : "NORMAL")));
		System.out.println(studentDataGroupTwoMap);
		
		Map<String, Set<Student>> studentDataGroupThreeMap = StudentDataBase.getAllStudents().stream()
		.collect(Collectors.groupingBy(Student::getName, LinkedHashMap::new, Collectors.toSet()));
		System.out.println(studentDataGroupThreeMap);
		
//		find top student in each grade
		Map<Integer, Optional<Student>> studentDataGroupTowMap1 = StudentDataBase.getAllStudents().stream()
		.collect(Collectors.groupingBy(Student::getGradeLevel, Collectors.maxBy(Comparator.comparing(Student::getGpa))));
		System.out.println(studentDataGroupTowMap1);
		
//		collectingAndThen() this method will remove optional
		Map<Integer, Student> studentDataGroupTowMap1a = StudentDataBase.getAllStudents().stream()
				.collect(Collectors.groupingBy(Student::getGradeLevel, Collectors.collectingAndThen(Collectors.maxBy(Comparator.comparing(Student::getGpa))
						,Optional::get)));
				System.out.println(studentDataGroupTowMap1a);
				
//		find least student in each grade
		Map<Integer, Optional<Student>> studentDataGroupTowMap2 = StudentDataBase.getAllStudents().stream()
				.collect(Collectors.groupingBy(Student::getGradeLevel, Collectors.minBy(Comparator.comparing(Student::getGpa))));
				System.out.println(studentDataGroupTowMap2);
		
//		collectingAndThen() this method will remove optional
		Map<Integer, Student> studentDataGroupTowMap2b = StudentDataBase.getAllStudents().stream()
						.collect(Collectors.groupingBy(Student::getGradeLevel, Collectors.collectingAndThen(Collectors.minBy(Comparator.comparing(Student::getGpa))
								,Optional::get)));
		System.out.println(studentDataGroupTowMap2b);
		
		Predicate<Student> gpaPredicate = student -> student.getGpa() >= 3.8;
		Map<Boolean, List<Student>> studentDataPartitioningOneMap = StudentDataBase.getAllStudents().stream()
				.collect(Collectors.partitioningBy(gpaPredicate));
		System.out.println(studentDataPartitioningOneMap);
						
		
		
	}

}
