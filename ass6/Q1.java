import java.util.Scanner;
import java.util.*;
class Q1{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		//int d=a/b;
		//System.out.println("result : "+ d);
		try{
			System.out.println("enter two number : ");
			int a=sc.nextInt();
			int b=sc.nextInt();
			int c=a/b;
			System.out.println("result is : "+c);
		}catch(ArithmeticException ae){
			System.out.println(ae);
			System.out.println("divided by zero Exception\n");
		}catch(NumberFormatException ne){
			System.out.println(ne);
			System.out.println("Invalid number Exception\n");
		}catch(Exception e){
			System.out.println(e);
			System.out.println("handele any Exception\n");
		}
	}
}