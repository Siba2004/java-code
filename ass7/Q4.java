import java.util.Scanner;
import java.util.*;
class Q4{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the string : ");
		String str1=sc.nextLine();
		String str2=str1.toLowerCase();
		int vowels=0;
		int consonant=0;
		for(int i=0;i<=str2.length()-1;i++){
			if(str2.charAt(i)=='a' ||str2.charAt(i)=='e' ||str2.charAt(i)=='i' ||str2.charAt(i)=='o' ||str2.charAt(i)=='u'){
				vowels++;
			}else{
				consonant++;
			}
		}
		System.out.println("the no of vowels are : "+vowels+"\n"+"the no of consonant are : "+consonant);
	}
}
/*enter the string : 
Siba Sankar DASH
the no of vowels are : 5
the no of consonant are : 11
*/