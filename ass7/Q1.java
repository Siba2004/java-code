/*1. Write a java program to take a string as input from the user and test different
methods of string class.
a. Find the length of the string
b. Find the character available at index 4
c. Find the first index of “a” in the string
d. Find the last index of “a” in the string
e. Display the string in all uppercase letters
f. Display the string in all lowercase letters
g. Take another string as input and perform all the case sensitive and case
insensitive comparisons.*/


import java.util.Scanner;
import java.util.*;
class Q1{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the string : ");
		String str=sc.nextLine();
		System.out.println("string lengthis "+ str.length());
		System.out.println("idex 4 value is  "+ str.charAt(4));
		System.out.println("the fast index is 'a' "+ str.indexOf("a"));
		System.out.println("the last index is 'a' "+ str.lastIndexOf("a"));
		System.out.println("string int upper case "+ str.toUpperCase());
		System.out.println("string in lower case "+ str.toLowerCase());
		System.out.println("enter second string : ");
		String str2=sc.nextLine();
		System.out.println("string with equals "+ str.equals(str2));
		System.out.println("string with == symbol "+ (str==str2));
		System.out.println("string lengthis "+ str.equalsIgnoreCase(str2));
		
	}
}/*enter the string : 
akshya
string lengthis 6
idex 4 value is  y
the fast index is 'a' 0
the last index is 'a' 5
string int upper case AKSHYA
string in lower case akshya
enter second string : 
akash
string with equalsfalse
string with == symbol false
string lengthis false
*/