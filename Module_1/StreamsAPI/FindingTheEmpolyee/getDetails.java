package FindingTheEmpolyee;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class getDetails 
{
	public static void main(String[] args) {
		
		List<EmployeeDetails> list = new ArrayList<>();
		
		list.add(new EmployeeDetails(1,"Sasi", 15000)) ;
		list.add(new EmployeeDetails(2,"SivaKumar", 60000)) ;
		list.add(new EmployeeDetails(3,"Uma", 40000)) ;
		list.add(new EmployeeDetails(4,"Vishnu Prasanth", 4000000)) ;
		
		
		List<EmployeeDetails> result = list.stream().filter(emp -> emp.salary < 20000)
				.collect(Collectors.toList()) ;
		
		for(EmployeeDetails i : result )
		{
			System.out.println(i.name);
		}
		

	}

}
