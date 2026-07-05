package defaultMethods;

import java.util.Comparator;
import java.util.List;
import java.util.function.Consumer;

import consumerInterface.Student;
import consumerInterface.StudentDataBase;

public class CollectionsDemo {

	static Consumer<Student> studentConsumer = (student -> System.out.println(student));
	public static void sortByName(List<Student> studentList){
		System.out.println("After sortByName : ");
		Comparator<Student> nameComparator = Comparator.comparing(Student::getName);
		studentList.sort(nameComparator);
		studentList.forEach(studentConsumer);
		}

		public static void sortByGPA(List<Student> studentList){
		System.out.println("After sortByGPA : ");
		Comparator<Student> gpaComparator = Comparator.comparing(Student::getGpa);
		studentList.sort(gpaComparator);
		studentList.forEach(studentConsumer);
		}

		public static void sortByGradeAndName(List<Student> studentList){
		System.out.println("After sortByGradeAndName : ");
		Comparator<Student> gradeComparator = Comparator.comparing(Student::getGradeLevel);
		Comparator<Student> nameComparator = Comparator.comparing(Student::getName);
		studentList.sort(gradeComparator.thenComparing(nameComparator));
		studentList.forEach(studentConsumer);
		}
		
		public static void sortByNullsFirst(List<Student> studentList){
			System.out.println("After sortByGradeAndName : ");
			Comparator<Student> gradeComparator = Comparator.comparing(Student::getGradeLevel);
			Comparator<Student> nameComparator = Comparator.comparing(Student::getName);
			studentList.sort(Comparator.nullsFirst(gradeComparator.thenComparing(nameComparator)));
			studentList.forEach(studentConsumer);
			}
		
		public static void sortByNullsLast(List<Student> studentList){
			System.out.println("After sortByGradeAndName : ");
			Comparator<Student> gradeComparator = Comparator.comparing(Student::getGradeLevel);
			Comparator<Student> nameComparator = Comparator.comparing(Student::getName);
			studentList.sort(Comparator.nullsLast(gradeComparator.thenComparing(nameComparator)));
			studentList.forEach(studentConsumer);
			}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Befor sorting : ");
		List<Student> studentList = StudentDataBase.getAllStudents();
		studentList.forEach(studentConsumer);
//		sortByName(studentList);
		sortByGradeAndName(studentList);

	}

}
