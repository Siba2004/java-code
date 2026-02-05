import java.util.Scanner; 
class Student{
	String name;
	int age;
	int rollno;
	static int count=1;
	Student(String name,int age,int rollno){
		this.name=name;
		this.age=age;
		this.rollno=rollno;
	}
	public void display(){
	    System.out.println("No of student "+ count+" ");
		System.out.println("NAME "+"AGE "+"ROLLNO ");
		System.out.println(this.name+" "+this.age+" "+this.rollno);
		count++;
	}
}

class Q2{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the no of student : ");
		int size=Integer.parseInt(sc.nextLine());
		Student[] student=new Student[size];
		for(int i=0;i<size;i++){
			System.out.println("enter the name of "+(i+1)+" student");
			String name=sc.nextLine();
			System.out.println("enter the age of "+(i+1)+"student");
			int age=Integer.parseInt(sc.nextLine());
			System.out.println("enter the rollno of "+(i+1)+"student");
			int rollno=Integer.parseInt(sc.nextLine());
			Student ob=new Student(name,age,rollno);
			student[i]=ob;
		}
		for(Student ob:student){
			ob.display();
		}
	}
}