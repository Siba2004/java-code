import java.util.Scanner;
class Q2{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		System.out.print("please enter the size : ");
		int size=sc.nextInt();
		int[] arr=new int[size];
		System.out.println("enter the array element : ");
		for(int i=0;i<size;i++){
			arr[i]=sc.nextInt();
		}
		for(int i=0;i<size;i++){
			for(int j=0;j<size-i-1;j++){
				if(arr[j]>arr[j+1]){
					int temp=arr[j];
					arr[j]=arr[j+1];
					arr[j+1]=temp;
				}
			}

		}
		System.out.println("the array elements are : ");
		for(int n: arr){
			System.out.print(n+"\t");
		}
	}
}