package consumerInterface;

import java.util.ArrayList;
import java.util.List;


public class Student {
	
	private String name;
	private int gradeLevel;
	public double getGpa() {
		return gpa;
	}
	public void setGpa(double gpa) {
		this.gpa = gpa;
	}
	private String gender;
	private double gpa;
	private int noteBook;
public int getNoteBook() {
		return noteBook;
	}
	public void setNoteBook(int noteBook) {
		this.noteBook = noteBook;
	}
	//	@Override
//	public String toString() {
//		return "Student [name=" + name + ", gender=" + gender + ", age=" + age + ", gradeLevel=" + gradeLevel + "]";
//	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Student(String name, int gradeLevel, String gender, double gpa, List<String> activiteList, int noteBook) {
		super();
		this.name = name;
		this.gradeLevel = gradeLevel;
		this.gender = gender;
		this.gpa = gpa;
		this.activiteList = activiteList;
		this.noteBook = noteBook;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public int getGradeLevel() {
		return gradeLevel;
	}
	public void setGradeLevel(int gradeLevel) {
		this.gradeLevel = gradeLevel;
	}
	List<String> activiteList = new ArrayList<>();
	public List<String> getActiviteList() {
		return activiteList;
	}
	public void setActiviteList(List<String> activiteList) {
		this.activiteList = activiteList;
	}
	@Override
	public String toString() {
		return "Strudent[name = "+name+", gender="+gender+",gpa="+gpa+"+gradeLevel="+gradeLevel+"+activiteList="+activiteList+", noteBook = "+noteBook+"]";
		
	}

}
