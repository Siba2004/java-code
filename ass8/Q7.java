/*Write a Java program to create a priority queue, add some numbers and print out the
elements of the priority queue.
a. Display the head element of the queue.
b. Remove the head element of the queue.
c. Remove a number from the queue.
d. Check if the queue contains 10 or not*/
import java.util.Scanner;
import java.util.*;

class Q7{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		PriorityQueue<Integer> nums=new PriorityQueue<>();
		System.out.println("enter how many numbers you want to enter : ");
		int n=Integer.parseInt(sc.nextLine());
		for(int i=0;i<n;i++){
			System.out.println("enter the number : ");
			int num=Integer.parseInt(sc.nextLine());
			nums.add(num);
		}
		System.out.println(nums);
		System.out.println("the head element of the queue : "+nums.peek());
		System.out.println("After Remove the head element of the queue : ");
		nums.poll();
		System.out.println(nums);
		System.out.println("enter the number you want to remove : ");
		int s=Integer.parseInt(sc.nextLine());
		nums.remove((Integer)s);
		System.out.println("After Remove a number from the queue : ");
		System.out.println(nums);
		System.out.println("Check if the queue contains 10 or not : "+ nums.contains(10));
	}
}
/*enter how many numbers you want to enter : 
6
enter the number : 
25
enter the number : 
36
enter the number : 
24
enter the number : 
10
enter the number : 
38
enter the number : 
27
[10, 24, 25, 36, 38, 27]
the head element of the queue : 10
After Remove the head element of the queue : 
[24, 27, 25, 36, 38]
enter the number you want to remove : 
36
After Remove a number from the queue : 
[24, 27, 25, 38]
Check if the queue contains 10 or not : false
*/