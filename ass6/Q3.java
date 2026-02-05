import java.util.Scanner;
import java.util.*;
class InvalidAgeException extends Exception{
	InvalidAgeException(String message){
		super(message);
	}
}
class Q3{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter your age : ");
		try{
			int age = sc.nextInt();
			if(age<0 || age>120){
				throw new InvalidAgeException("Invalid AGE or age can't be -ve\n");
			}
		}catch(Exception e){
			System.out.println(e);
			System.out.println("all Exception can handel\n");
		}
	}
}