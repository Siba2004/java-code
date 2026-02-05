import java.util.Scanner;
import java.util.*;
class Q2{
	public static void insertIntoArray(int[] arr,int size){
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the element : ");
		try{
			for(int i=0;i<size;i++){
				arr[i]=sc.nextInt();
			}
			for(int i=0;i<size;i++){
			System.out.println(arr[i]+" ");
			}
		}catch(ArrayIndexOutOfBoundsException ae){
			System.out.println(ae);
			System.out.println("IndexOutOfBoundsException\n");
		}catch(Exception e){
			System.out.println(e);
			System.out.println("handele all Exception\n");
		}
	}
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		int[] arr=new int[5];
		System.out.println("enter the size of the element : ");
		try{
			int size=sc.nextInt();
			insertIntoArray(arr,size);
			//for(int i=0;i<size;i++){
			//System.out.println(arr[i]+" ");
		//}
		}catch(ArrayIndexOutOfBoundsException ai){
			System.out.println("handel ArrayIndexOutOfBoundsException\n");
		}catch(Exception e){
			System.out.println("handel all Exception\n");
		}
	}
}