/*2. Write a java program to take and string as user input and reverse the sting without
using the built-in reverse() method. Also check if the string is palindrome or not.*/
import java.util.Scanner;
import java.util.*;
class Q2{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the string : ");
		String str1=sc.nextLine();
		String str2="";
		for(int i=str1.length()-1;i>=0;i--){
			str2+=str1.charAt(i);
		}
		System.out.println("the reverse string is : "+ str2);
		if(str1.equalsIgnoreCase(str2)){
			System.out.println("string is palindrom");
		}else{
			System.out.println("string is not palindrom");
		}
	}
}
/*enter the string : 
madam
the reverse string is : madam
string is palindrom
*/