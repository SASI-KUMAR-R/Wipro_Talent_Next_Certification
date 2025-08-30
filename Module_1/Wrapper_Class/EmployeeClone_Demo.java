
public class EmployeeClone_Demo implements Cloneable 
{
	String name;
	int id ;
	
	public EmployeeClone_Demo(String name, int id) {
		this.name = name ;
		this.id = id ; 
	}
	
	public EmployeeClone_Demo clone() {
		try {
			return (EmployeeClone_Demo) super.clone() ;
		} catch (CloneNotSupportedException e) {
			throw new RuntimeException(e) ;
		}
	}
	
	void display()
	{
		 System.out.println("Employee Name: " + name + ", ID: " + id);
	}
	
	public static void main(String[] args) {
		EmployeeClone_Demo e1 = new EmployeeClone_Demo("Arjun",1);
		EmployeeClone_Demo e2 = e1.clone();
		
		e2.display(); // CLONED 
	}

}
