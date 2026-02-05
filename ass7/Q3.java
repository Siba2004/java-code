/*3. Write a Java program to reverse the order of words in a given string. The program
should take a string input containing multiple words separated by spaces, reverse
the order of the words, and output the resulting string
I/P: Java Programming Language
O/P: Language Programming Java*/
import java.util.Scanner;
import java.util.*;
class Q3{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the string : ");
		String str1=sc.nextLine();
		String arr[]=str1.split(" ");
		String str2=" ";

		for(int i=arr.length-1;i>=0;i--){
			str2+=arr[i]+" ";
		}
		System.out.println("After reverse the string is : "+ str2);
	}
}
/*enter the string : 
Java Programming Language
After reverse the string is :  Language Programming Java */