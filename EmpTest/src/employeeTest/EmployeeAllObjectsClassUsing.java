package employeeTest;

public class EmployeeAllObjectsClassUsing {
	
	String name;
	int salary;
	int id;
	
	// Constructor
	EmployeeAllObjectsClassUsing(String name, int salary, int id){
		this.name = name;
		this.salary = salary;
		this.id = id;
	}
	
	// toString() method
	@Override
	public String toString() {
		return "Employee [name=" + name + ", salary=" + salary + ", id=" + id + "]";
	}
	
	// hashCode() method
	@Override
	public int hashCode() {
		return id; // using id as unique identifier
	}
	
	// equals() method
	@Override
	public boolean equals(Object obj) {
		if (this == obj) return true; // same reference
		if (obj instanceof EmployeeAllObjectsClassUsing) {
			EmployeeAllObjectsClassUsing emp = (EmployeeAllObjectsClassUsing) obj;
			return this.id == emp.id && this.name.equals(emp.name) && this.salary == emp.salary;
		}
		return false;
	}

	public static void main(String[] args) {
		
		EmployeeAllObjectsClassUsing emp1 = new EmployeeAllObjectsClassUsing("Nagarjuna", 100, 100);
		EmployeeAllObjectsClassUsing emp2 = new EmployeeAllObjectsClassUsing("Nagarjuna", 100, 100);
		EmployeeAllObjectsClassUsing emp3 = new EmployeeAllObjectsClassUsing("Gani", 200, 200);

		// toString()
		System.out.println(emp1.toString());  
		System.out.println(emp2);  // automatically calls toString()
		
		// hashCode()
		System.out.println("emp1 hashCode: " + emp1.hashCode());
		System.out.println("emp3 hashCode: " + emp3.hashCode());
		
		// equals()
		System.out.println("emp1 equals emp2? " + emp1.equals(emp2));
		System.out.println("emp1 equals emp3? " + emp1.equals(emp3));
	}
}
