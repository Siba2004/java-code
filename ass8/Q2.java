/*2. You are tasked with managing a list of Product objects for an e-commerce application.
Define a Product class with properties id, name, and price. Create a LinkedList<Product>
to store 5 products. And add products to the list. Iterate over the list and display all
product names and their prices. Find the product with the highest price (consider each
product has a unique price) and display the product details.*/
import java.util.Scanner;
import java.util.*;
import java.util.ArrayList;
import java.util.Iterator;
class Employee{
	int id;
	String name;
	double salary;

	Employee(int id,String name,double salary){
		this.id=id;
		this.name=name;
		this.salary=salary;
	}
	public void display(){
		System.out.println("ID : "+this.id+" NAME : "+this.name+" salary : "+this.salary);
	}
}
class Q2{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		ArrayList<Employee> emp=new ArrayList<>();
		System.out.println("enter the number of employes : ");
		int num=Integer.parseInt(sc.nextLine());
		for(int i=0;i<num;i++){
			System.out.println("enter the id for employe "+(i+1)+" : ");
			int id=Integer.parseInt(sc.nextLine());
			System.out.println("enter the name for employe "+(i+1)+" : ");
			String name=sc.nextLine();
			System.out.println("enter the salary for employe "+(i+1)+" : ");
			double salary=Double.parseDouble(sc.nextLine());
			emp.add(new Employee(id,name,salary));
		}
		Iterator itr=emp.iterator();
		while(itr.hasNext()){
			System.out.println(itr.next()+ " ");
		}
		Employee max=emp.get(0);
		for(Employee e:emp){
			if(e.salary>max.salary){
				max=e;
			}
		}
		System.out.println("the employee having highest salary : ");
		 max.display();
	}
}