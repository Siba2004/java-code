abstract class Employee{
	 String name;
	int employeeId;
	double baseSalary;
	Employee(String name,int employeeId,double baseSalary){
		this.name=name;
		this.employeeId=employeeId;
		this.baseSalary=baseSalary;
	}
	abstract public double calculateSalary();
	abstract public void displayDetails();
}
class Manager extends Employee{
	int teamSize,projectManaged;
	Manager(String name,int employeeId,double baseSalary,int teamSize,int projectManaged){
		super(name,employeeId,baseSalary);
		this.teamSize=teamSize;
		this.projectManaged=projectManaged;
	}
	public double calculateSalary(){
		return baseSalary+this.teamSize*1000+this.projectManaged*2000;
	}
	public void displayDetails(){
		System.out.println("Manager details \n");
		System.out.println("name: "+name);
		System.out.println("EmployeeId: "+employeeId);
		System.out.println("salary: "+baseSalary);
		System.out.println("teamSize: "+teamSize);
		System.out.println("projectManaged: "+projectManaged);
		System.out.println("salary : "+this.calculateSalary());
	}
}
class Engineer extends Employee{
	String progrmmingLanguage;
	int yearsOfExperience;
	Engineer(String name,int employeeId,double baseSalary,String progrmmingLanguage,int yearsOfExperience){
		super(name,employeeId,baseSalary);
		this.progrmmingLanguage=progrmmingLanguage;
		this.yearsOfExperience=yearsOfExperience;
	}
	public double calculateSalary(){
		return baseSalary+this.yearsOfExperience * 500;
	}
	public void displayDetails(){
		System.out.println("Manager details \n");
		System.out.println("name: "+name);
		System.out.println("EmployeeId: "+employeeId);
		System.out.println("programming language : "+progrmmingLanguage);
		System.out.println("year of experience : "+yearsOfExperience);
		System.out.println("salary : "+this.calculateSalary());
	}
}
class Q7{
	public static void main(String[] args) {
		Manager n=new Manager("sibun",21,5000,5,10);
		n.displayDetails();
		Engineer e=new Engineer("sankar",11,2000,"java",7);
		e.displayDetails();
	}
}