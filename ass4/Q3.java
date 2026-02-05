import java.util.Scanner; 
class Book{
	String title;
	String author;
	double price;
	
	Book(String title,String author,double price){
		this.title=title;
		this.author=author;
		this.price=price;
	}
	public void display(){
		System.out.println(this.title+" "+this.author+" "+this.price);
	}
}

class Q3{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the no of book : ");
		int size=Integer.parseInt(sc.nextLine());
		Book[] book=new Book[size];
		for(int i=0;i<size;i++){
			System.out.println("enter the title of book : ");
			String title=sc.nextLine();
			System.out.println("enter the author of book : ");
			String author=sc.nextLine();
			System.out.println("enter the price of the book : ");
			double price=Double.parseDouble(sc.nextLine());
			Book ob=new Book(title,author,price);
			book[i]=ob;
		}
		System.out.println("title "+"author "+"price ");
		for(Book ob:book){
			ob.display();
		}
	}
}