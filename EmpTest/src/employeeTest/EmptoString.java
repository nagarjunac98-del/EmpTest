package employeeTest;

public class EmptoString {
	
	String name;
	int salary;
	
	EmptoString(String name, int salary){
		this.name= name;
		this.salary = salary;
		
	}
	
	@Override
	public String toString() {
		return "EmptoString[name = " + name + ",salary " + salary + "]" ;
				
		
		
	}
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		EmptoString emp = new EmptoString("Naga", 85000);
		EmptoString emp1 = new EmptoString("Reddy", 75000);
		EmptoString emp2 = new EmptoString("Anith", 50000);
		EmptoString emp3 = new EmptoString("Reddmma", 50000);
		
		System.out.println(emp.toString());
		System.out.println(emp1.toString());
		System.out.println(emp2.toString());
		System.out.println(emp3.toString());
		
		
		

	}

}
