package optional;

import java.util.Optional;

import consumerInterface.Student;
import consumerInterface.StudentDataBase;

public class WithOptional {
	public static Optional<String> getStudentNameOptional(){
//		Optional<Student> studentOptional = Optional.ofNullable(StudentDataBase.studentSupplier.get());
		Optional<Student> studentOptional = Optional.ofNullable(null); // Option.empty() will return
		if(studentOptional.isPresent()){
			studentOptional.get();
			return studentOptional.map(Student::getName);//map() method will return Optional<String>
		}
		return Optional.empty(); //Represent an optional object with no value
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Optional<String> stringOptional = getStudentNameOptional();
		if(stringOptional.isPresent()){
			System.out.println(stringOptional.get().length());
		}
	}

}
