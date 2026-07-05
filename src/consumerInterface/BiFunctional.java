package consumerInterface;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiFunction;
import java.util.function.Predicate;

public class BiFunctional {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Predicate<Student> studentLogic = student -> student.getGradeLevel() >= 3;
		
		
		BiFunction<List<Student>, Predicate<Student>, Map<String, Double>> biFunctional = 
				(students,predicate) -> {
					Map<String, Double> studentDetail = new HashMap<>();
					students.forEach(student -> {
						if(studentLogic.test(student)) {
							System.out.println(student.getName());
						}
					});
					return studentDetail;
				};
				
				System.out.println(biFunctional.apply(StudentDataBase.getAllStudents(), studentLogic));

	}

}
