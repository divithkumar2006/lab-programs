package Employee;

public class Employee {
	String name;
	String id;
	double salary;
	
	Employee(String name,String id,double salary){
	   this.name=name;
	   this.id=id;
	   this.salary=salary;
	}
	void display_details() {
		System.out.println("Employee name:"+this.name);
		System.out.println("Employee id:"+this.id);
		System.out.println("Employee salary:"+this.salary);
	}
	void increased_salary(double percentage) {
		double increment =(percentage*this.salary)/100;
		this.salary=increment+this.salary;
		System.out.println("increment salary of the employee is "+this.salary);
	}
    

public static void main(String[]args){
	Employee e1=new Employee("divith","nnm24is079",20000);
	Employee e2=new Employee("dishan","nnm24is078",10000);
	
	
	e1.display_details();
	e2.display_details();
	
	e1.increased_salary(2);
	e2.increased_salary(3);
	
	e1.display_details();
	e2.display_details();
	
	
	
}
}
	
	
	

	


