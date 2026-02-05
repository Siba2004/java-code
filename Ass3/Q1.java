import java.util.Scanner;
class Q1{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		System.out.print("please enter the size : ");
		int size=sc.nextInt();
		int[] arr=new int[size];
		System.out.println("enter the array element : ");
		for(int i=0;i<size;i++){
			arr[i]=sc.nextInt();
		}
		System.out.println("the array elements are : ");
		for(int n: arr){
			System.out.print(n+"\t");
		}
	}
}