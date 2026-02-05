import java.util.Scanner;
class Q4{
	public int findMax(int nsum[]){
		int max=nsum[0];
		for(int i=1;i<nsum.length;i++){
			if(max<nsum[i]){
				max=nsum[i];
			}
		}
		return max;
	}
	
	public static void main(String args[]){
		Q4 ob=new Q4();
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
		System.out.print("the largest element in the array is "+ob.findMax(arr));
	}
}