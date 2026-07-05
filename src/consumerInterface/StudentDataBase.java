package consumerInterface;

import java.util.Arrays;
import java.util.List;
import java.util.function.Supplier;

public class StudentDataBase {


	public static Supplier<Student> studentSupplier = () -> {
		return new Student("Adam", 2, "male", 3.6, Arrays.asList("swimming", "basketball","volleyball"),10);
	};
	/**
     * Total of 6 students in the database.
     * @return
     */
    public static List<Student> getAllStudents(){

        /**
         * 2nd grade students
         */
//        Student student1 = new Student(student1.setName("Adam"),student1.setGradeLevel(2), student1.setGpa(3.6), student1.setGender("male"), student1.setActiviteList(Arrays.asList("swimming", "basketball","volleyball"));
        Student student1 = new Student("Adam", 2, "male", 3.6, Arrays.asList("swimming", "basketball","volleyball"),10);
        Student student2 = new Student("Jenny",2,"female",3.8, Arrays.asList("swimming", "gymnastics","soccer"),11);
        /**
         * 3rd grade students
         */
        Student student3 = new Student("Emily",3,"female",4.0, Arrays.asList("swimming", "gymnastics","aerobics"),12);
        Student student4 = new Student("Dave",3,"male",3.9, Arrays.asList("swimming", "gymnastics","soccer"),13);
        /**
         * 4th grade students
         */
        Student student5 = new Student("Sophia",4,"female",3.5, Arrays.asList("swimming", "dancing","football"),14);
        Student student6 = new Student("James",4,"male",3.9, Arrays.asList("swimming", "basketball","baseball","football"),15);

        List<Student> students = Arrays.asList(student1,student2,student3,student4,student5,student6);
        return students;
    }
}
