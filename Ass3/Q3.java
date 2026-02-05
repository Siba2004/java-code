import java.util.Scanner;
class Q3{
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
		System.out.println("");
		int count=0;
		System.out.println("please enter the element u want to find : ");
		int ele=sc.nextInt();
		for(int i=0;i<size;i++){
			if(arr[i]==ele){
				count++;
			}
		}
		if(count > 0){
			System.out.println("the element is present **");
		}
		else{
			System.out.println("the element is not present !!");
		}
	}
}