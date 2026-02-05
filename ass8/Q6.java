/*You are tasked with managing a list of Product objects for an e-commerce application.
Define a Product class with properties id, name, and price. Create a LinkedList<Product>
to store 5 products. And add products to the list. Iterate over the list and display all
product names and their prices. Find the product with the highest price (consider each
product has a unique price) and display the product details.*/
import java.util.Scanner;
import java.util.*;
import java.util.LinkedList;
class Product{
	int id;
	String name;
	double price;

	Product(int id,String name,double price){
		this.id=id;
		this.name=name;
		this.price=price;
	}
	public void display(){
		System.out.println("Name : "+this.name+" Id : "+this.id+" salary : "+this.price);
	}
}
class Q6{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		LinkedList<Product> emp=new LinkedList<>();
		System.out.println("enter the number of products : ");
		int num=Integer.parseInt(sc.nextLine());
		for(int i=0;i<num;i++){
			System.out.println("enter the id of the product "+(i+1)+" : ");
			int id=Integer.parseInt(sc.nextLine());
			System.out.println("enter the name of the product "+(i+1)+" : ");
			String name=sc.nextLine();
			System.out.println("enter the price of the product "+(i+1)+" : ");
			double price=Double.parseDouble(sc.nextLine());
			emp.add(new Product(id,name,price));
		}
		
		
		Product max=emp.get(0);
		for(Product e:emp){
			if(e.price>max.price){
				max=e;
			}
		}
		System.out.println("the product having highest price : ");
		 max.display();
	}
}