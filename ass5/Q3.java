class Employee{
	String name;
	int employeeId;
	Employee(String name,int employeeId){
		this.name=name;
		this.employeeId=employeeId;
	}
	public void displayDetails(){
		System.out.println("Employee Name : "+this.name);
		System.out.println("Employee ID : "+this.employeeId);
	}
}
class Manager extends Employee{
	int teamSize;
	Manager(String name,int employeeId,int teamSize){
		super(name,employeeId);
		this.teamSize=teamSize;
	}
	public void displayDetails(){
		super.displayDetails();
		System.out.println("Teame Size : "+this.teamSize);
	}
}
class Director extends Manager{
	String department;
	Director(String name,int employeeId,int teamSize,String department){
		super(name,employeeId,teamSize);
		this.department=department;
	}
	public void displayDetails(){
		super.displayDetails();
		System.out.println("Teame Size : "+this.department);
	}
}
class Q3{
	public static void main(String[] args) {
		Employee e=new Employee("sibun",21);
		e.displayDetails();
		Manager m=new Manager("asish",112,7);
		m.displayDetails();
		Director d=new Director("subham",542,9,"developer");
		d.displayDetails();
	}
}