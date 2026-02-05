
/*6. Create a string using StringBuffer and perform the following tasks using built-in
methods. (Length of the inputted string must be more than 15)
a. Concatenate a new string with the existing string
b. Insert the string “ABCD” at the index 4
c. Delete characters from index 10 to 14
d. Replace “ABCD” with “WXYZ”
e. Reverse the string*/
import java.util.Scanner;
import java.util.*;
class Q6{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the string : ");
		StringBuffer s=new StringBuffer("hi what can i help you ");
		String str=sc.nextLine();
		s.append(str);
		System.out.println(s);
		s.insert(4,"ABCD");
		System.out.println(s);
		s.delete(10,15);
		System.out.println(s);
		s.replace(4,8,"WXYZ");
		System.out.println(s);
		s.reverse();
		System.out.println(s);
	}
}
/*enter the string : 
siba
hi what can i help you siba
hi wABCDhat can i help you siba
hi wABCDhan i help you siba
hi wWXYZhan i help you siba
abis uoy pleh i nahZYXWw ih
*/
