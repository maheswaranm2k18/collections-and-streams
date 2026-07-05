package consumerInterface;

import java.util.List;
import java.util.function.BiConsumer;

public class BiConsumerTest1 {

	public static void addtion() {
		BiConsumer<Integer, Integer> addResult = (a,b) -> System.out.println(a+b);
		addResult.accept(1, 1);
	}
	
	static void subtraction() {
		BiConsumer<Integer, Integer> subResult = (a,b) -> System.out.println(a-b);
		subResult.accept(1, 1);
	}
	
	static void byNameAndGrade() {
		BiConsumer<String, Integer> list = (name,grade) -> System.out.println(name+" : "+ grade);
		List<Student> studentList = StudentDataBase.getAllStudents();
		studentList.forEach((p) -> list.accept(p.getName(), p.getGradeLevel()));
	}
	
	static void byNameAndGradeCondition() {
		BiConsumer<String, Integer> list = (name,grade) -> System.out.println(name+" : "+ grade);
		List<Student> studentList = StudentDataBase.getAllStudents();
		studentList.forEach((p) ->{
			if(p.getGradeLevel() > 3) {
				list.accept(p.getName(), p.getGradeLevel());
			}
		});
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		BiConsumer<Integer, String> keyValue = (a,b) -> System.out.println(a + "  "+ b);
		keyValue.accept(1, "Mahes");
//		keyValue.andThen(1, "Mahes").and
		
		addtion();
		byNameAndGrade();
		byNameAndGradeCondition();

	}

}
