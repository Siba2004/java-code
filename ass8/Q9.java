/*Write a Java program to create a HashMap to store student roll (key) and name (value).
a. Display the student details.
b. Add one more student to the collection.
c. Extract the roll numbers from the map and store into another collection, then
display.
d. Extract the student names from map and display.
e. Search a student by name.
f. Update name of a student.
g. Remove a student by using his roll number.*/
import java.util.*;
import java.util.Scanner;

class Q9{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		HashMap<Integer,String> map=new HashMap<>();
		System.out.println("enter how many numbers of student you want to enter : ");
		int n=Integer.parseInt(sc.nextLine());
		for(int i=0;i<n;i++){
			System.out.print("enter the roll number : ");
			int roll=Integer.parseInt(sc.nextLine());
			System.out.print("enter the name : ");
			String name=sc.nextLine();
			map.put(roll,name);
		}
		System.out.println(map);
		System.out.println("Add one more student to the collection : ");
		map.put(9,"siba");
		System.out.println(map);
		System.out.println("Extract the roll numbers from the map and store into another collection, then display : ");
		Set<Integer> set=map.keySet();
		System.out.println("the roll no of alll the student " + set);
		System.out.println("student name : "+map.values());
		System.out.println("enter name to search : ");
		String s=sc.nextLine();
		System.out.println("if present : "+map.containsValue(sc.nextLine()));
		System.out.println("enter roll for update the name : ");
		int x=Integer.parseInt(sc.nextLine());
		System.out.print("enter the name : ");
		map.put(x,sc.nextLine());
		System.out.print("enter the roll to remove : ");
		map.remove(Integer.parseInt(sc.nextLine()));
		System.out.println("the list is : "+ map);
	}
}