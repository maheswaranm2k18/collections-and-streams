package consumerInterface;

import java.util.List;
import java.util.function.BiPredicate;

public class BiPredicates {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		BiPredicate<Integer, Double> biPredicate = (gradLevel,gpa) -> gradLevel >= 3 && gpa >= 3;
		List<Student> studentList = StudentDataBase.getAllStudents();
		studentList.forEach(s -> {
			if(biPredicate.test(s.getGradeLevel(), s.getGpa())) {
				System.out.println(s);
			}
		});

	}

}
