package StreamsAPI;

import java.util.Arrays;
import java.util.List;

public class EmployeeDataBase {
	
	static public List<Employee> getListData(){
	Employee emp1 = new Employee(1,"Mahes",007);
	Employee emp2 = new Employee(2,"Ram",007);
	Employee emp3 = new Employee(3,"Sam",007);
	Employee emp4 = new Employee(4,"RRR",006);
	Employee emp5 = new Employee(5,"NTR",006);
	Employee emp6 = new Employee(6,"SK",006);
	Employee emp7 = new Employee(7,"Ranjith",007);
	Employee emp8 = new Employee(8,"Ajay",007);
	
	List<Employee> listOfEmployee = Arrays.asList(emp1, emp2, emp3, emp4, emp5, emp6, emp7, emp8);
	return listOfEmployee;
	}
	

}
