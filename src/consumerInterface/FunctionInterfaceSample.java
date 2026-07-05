package consumerInterface;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Predicate;

public class FunctionInterfaceSample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Function<List<Student>, Map<String,Double>> studentFunctions = (students -> {
			Map<String,Double> studentDetails = new HashMap<>();
			students.forEach(student -> {
				studentDetails.put(student.getName(), student.getGpa());
			});
			return studentDetails;
		});

		System.out.println(studentFunctions.apply(StudentDataBase.getAllStudents()));
		
		Predicate<Student> logic = student -> student.getGpa() > 3; 
		
		Function<List<Student>, Map<String,Double>> studentFunctions1 = (students -> {
			Map<String,Double> studentDetails = new HashMap<>();
			students.forEach(student -> {
				if(logic.test(student)) {
					studentDetails.put(student.getName(), student.getGpa());
				}
			});
			return studentDetails;
		});

		System.out.println(studentFunctions1.apply(StudentDataBase.getAllStudents()));
	}

}
