package optional;

import consumerInterface.Student;
import consumerInterface.StudentDataBase;

public class WithOutOptional {

	public static String getStudentName() {
//		Student student = StudentDataBase.studentSupplier.get();
		Student student = null;
		if(student != null) {
			return student.getName();
		}
		return null;
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String name = getStudentName();
		if(name != null){
			System.out.println("Length of the student Name : "+name.length());
		} 
		else {
			System.out.println("Name not found");
		}
	}

}
