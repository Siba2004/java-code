//5. Write a JAVA program to sort an array of names (strings) as per alphabetical order.
import java.util.Scanner;
import java.util.*;
class Q5{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String[] str1={"SIBA","Asish","Subham","Aditya","Ajaya"};
		String str2="";
		for(int i=0;i<str1.length-1;i++){
			for(int j=i+1;j<str1.length;j++){
				if(str1[i].compareTo(str1[j])>0){
					str2=str1[i];
					str1[i]=str1[j];
					str1[j]=str2;
				}
			}
		}
		System.out.println("the sorted string is : ");
		for(int i=0;i<=str1.length-1;i++){
			System.out.println(str1[i]);
		}
	}
}
/*enter the string : 
the sorted string is : 
Aditya
Ajaya
Asish
SIBA
Subham
*/