package consumerInterface;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class ConsumerExample {
	
	static void printName() {
		Consumer<Student> listOfStudent = p -> System.out.println(p);
		List<Student> personList = StudentDataBase.getAllStudents();
		personList.forEach(listOfStudent);
	}
	
	static void printNameandActivites() {
		Consumer<Student> listOfStudent = p -> System.out.print(p.getName());
		Consumer<Student> listOfStudentActivite = p -> System.out.println("=====>"+p.getActiviteList());
		List<Student> personList = StudentDataBase.getAllStudents();
		personList.forEach(listOfStudent.andThen(listOfStudentActivite));
	}
	
	static void printNameandActivitesUseConditions() {
		Consumer<Student> listOfStudent = p -> System.out.print(p.getName());
		Consumer<Student> listOfStudentActivite = p -> System.out.println("=====>"+p.getActiviteList());
		Consumer<Student>  c2= p -> System.out.print(p.getName().toUpperCase());
		List<Student> personList = StudentDataBase.getAllStudents();
		personList.forEach((s) -> {
			if(s.getGradeLevel()>=3 && s.getGpa()>3.9) {
				c2.andThen(listOfStudent).accept(s);
			}
		});
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Consumer<String> c1 = (s) -> System.out.println(s.toUpperCase());
	     c1.accept("java8");
	     printName();
	     printNameandActivites();
	     printNameandActivitesUseConditions();

	}

}
