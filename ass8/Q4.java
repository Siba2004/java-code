/*4. Write a program to check if a given string containing parentheses is balanced. 
Use a stack to solve the problem.*/
import java.util.Scanner;
import java.util.Stack;
import java.util.*;
class Q4{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		Stack<Character> stack=new Stack<>();
		System.out.println("enter a String : ");
		String s=sc.nextLine();
		int open=0,close=0;
		for(int i=0;i<s.length();i++){
			stack.push(s.charAt(i));
			if(stack.peek()=='('){
				open++;
			}else if(stack.peek()==')'){
				close++;
			}
		}
		if(open==close){
			System.out.println("the parentheses are balanced");
		}else{
			System.out.println("the parentheses are not balanced");
		}
	}
}