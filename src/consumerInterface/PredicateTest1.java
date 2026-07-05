package consumerInterface;

import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class PredicateTest1 {

    static Predicate<Student> p1 = (s) -> s.getGradeLevel()>=3;

    static Predicate<Student> p2 = (s) -> s.getGpa()>=3.9;
    static Predicate<Student> p3 = (s) -> s.getName().length() <= 4;
    
    static void filterByNameLength() {
    	List<Student> studentList = StudentDataBase.getAllStudents();
    	studentList.forEach(s -> {
    		if(p3.test(s)) {
    			System.out.println(s.getName());
    		}
    	});
    }
    
    static void filterByGrad() {
    	List<Student> studentList = StudentDataBase.getAllStudents();
    	studentList.forEach(s -> {
    		if(p1.test(s)) {
    			System.out.println(s.getName()+"   "+s.getGradeLevel());
    		}
    	});
    }
    
    static void filterByConditions() {
    	List<Student> studentList = StudentDataBase.getAllStudents();
    	studentList.forEach(s -> {
    		if(p1.and(p2).test(s)) {
    			System.out.println(s.getName()+"   "+s.getGradeLevel());
    		}
    	});
    }

    public static void main(String[] args) {
    	List<Student> studentList = StudentDataBase.getAllStudents();
    	studentList.stream().filter(p1).forEach(s -> System.out.println(s.getName()));
    	
    	filterByNameLength();
    	filterByGrad();
    	filterByConditions();
    }
}