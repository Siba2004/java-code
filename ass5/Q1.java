class Person{
	String name;
	String dob;
	Person(String name,String dob){
		this.name=name;
		this.dob=dob;
	}
	public void personDetails(){
		System.out.println("Name : "+this.name);
		System.out.println("Date of Barth : "+this.dob);
	}
}
class Employee extends Person{
	String companyName;
	int employeeId;
	Employee(String name,String dob,String companyName,int employeeId){
		super(name,dob);
		this.companyName=companyName;
		this.employeeId=employeeId;
	}
	public void employeeDetails(){
		super.personDetails();
		System.out.println("company Name : "+this.companyName);
		System.out.println("Employee ID : "+this.employeeId);
	}
}
class Q1{
	public static void main(String[] args) {
		Person op=new Person("Sibun","13-02-2004");
		op.personDetails();
		Employee ob=new Employee("sibun","13-02-2004","TATA",137);
		ob.employeeDetails();
	}
}