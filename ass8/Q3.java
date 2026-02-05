/*3. You are given a sequence of operations to simulate using a Stack.
a. Create a Stack<Integer>.
b. Push 5 integers onto the stack.
c. Pop an integer from the stack and display it.
d. Check if a specific number is present in the stack.
e. Peek the top element without removing it.
f. Print the final stack after performing all operations.*/
import java.util.Stack;
import java.util.Scanner;
import java.util.*;
class Q3{
	public static void main(String[] args) {
		Stack<Integer> stack=new Stack<>();
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the number of inputs : ");
		int num=sc.nextInt();
		for(int i=0;i<num;i++){
			System.out.println("enter the number : ");
			int n=sc.nextInt();
			stack.push(n);
		}
		System.out.println("pop"+stack.pop());
		System.out.println("enter the number to check if the number is present or not : ");
		int k=sc.nextInt();
		System.out.println(stack.contains(k));
		System.out.println("the top element in the stack is : "+stack.peek());
		System.out.println("the final element in the stack is : "+stack);
	}
}