import java.util.ArrayList;
import java.util.*;
import java.util.Iterator;
import java.util.Scanner;
class Q1{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		ArrayList<Integer> nums=new ArrayList<>();
		for(int i=0;i<10;i++){
			System.out.println("enter a numbers : ");
			int num=sc.nextInt();
			nums.add(num);
		}

		System.out.println("by using for loop");
		for(int i=0;i<nums.size();i++){
			System.out.println(nums.get(i));
		}

		System.out.println("by using for each loop : ");
		for(Object n: nums){
			System.out.println(n+" ");
		}

		System.out.println("by using for each method :");
		nums.forEach(n->System.out.println(n+ " "));
		
		System.out.println("by using itorator :");
		Iterator itr=nums.iterator();
		while(itr.hasNext()){
			System.out.println(itr.next()+" ");
		}

		System.out.println("Update the 4th index value to 100 : "+nums.set(4,100));
		for(int i=0;i<nums.size();i++){
			System.out.println(nums.get(i));
		}

		System.out.println("At the 6th index insert 500 : ");
		nums.add(6,500);
		for(int i=0;i<nums.size();i++){
			System.out.println(nums.get(i));
		}
		System.out.println("Remove the 2nd index value :"+nums.remove(2));
		for(int i=0;i<nums.size();i++){
			System.out.println(nums.get(i));
		}

		System.out.println("Remove 100 from the list : ");
		Integer s=100;
		nums.remove(s);
		nums.forEach(n->System.out.println(n+ " "));

		System.out.println("Find the current index of 500 : "+nums.indexOf(500));
		nums.forEach(n->System.out.println(n+ " "));

		System.out.println("Sort the list in both ascending and descending order: ");
		Collections.sort(nums);
		nums.forEach(n->System.out.println(n+ " "));
		System.out.println("\n");
		Collections.reverse(nums);
		nums.forEach(n->System.out.println(n+ " "));

		System.out.println("Take an integer k as input and find the kth largest number if k is valid");
		int k=sc.nextInt();
		if(k>nums.size()){
			System.out.println("k is not valid");
		}
		else{
			System.out.println(k+"the highest element is: "+ nums.get(k));
		}
	}
}