package consumerInterface;

import java.util.List;
import java.util.function.Consumer;

public class ConsumerTest1 {
	static void byName() {
		Consumer<Student> studentName = p -> System.out.println(p.getName());
		List<Student> studentList = StudentDataBase.getAllStudents();
		studentList.forEach(studentName);
	}
	
	static void printNameAndGrad() {
//		Consumer<Student> studentName = p -> System.out.print(p.getName());
//		Consumer<Student> studentGrad = p -> System.out.println(p.getGradeLevel());
//		List<Student> studentList = StudentDataBase.getAllStudents();
//		studentList.forEach(studentName.andThen(studentGrad));
		
		
		Consumer<Student> studentName = p -> System.out.println(p.getName() +"   "+p.getGradeLevel());
		List<Student> studentList = StudentDataBase.getAllStudents();
		studentList.forEach(studentName);
	}

	static void bySearchCondition() {
		Consumer<Student> studentGrade = p -> System.out.println(p.getName() +"   "+p.getGradeLevel());
		List<Student> studentList = StudentDataBase.getAllStudents();
		studentList.forEach(s -> {
			if(s.getGradeLevel() > 3) {
				studentGrade.accept(s);
			}
		});
	}
	
	
	public static void main(String args[]) {
		Consumer<Integer> consumer = p->System.out.println(p);
		consumer.accept(23);
		byName();
		printNameAndGrad();
		bySearchCondition();
	}


}
