import java.util.Scanner; 
class emp{
	int eid;
	String name;
	double salary;
	emp(int eid,String name,double salary){
		this.eid=eid;
		this.name=name;
		this.salary=salary;
	}
	public void display(){
		System.out.println("EID "+"NAME "+"SALARY ");
		System.out.println(this.eid+" "+this.name+" "+this.salary);
	}
}

class Q1{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the eid : ");
		int eid=Integer.parseInt(sc.nextLine());
		System.out.println("enter the name : ");
		String name=sc.nextLine();
		System.out.println("enter the salary : ");
		double salary=Double.parseDouble(sc.nextLine());
		emp ob=new emp(eid,name,salary);
		ob.display();
	}
}