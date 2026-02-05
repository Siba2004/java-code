import java.util.Scanner;
class Q5{
	public int[] readArray(int size){
		Scanner sc=new Scanner(System.in);
		int[] arr=new int[size];
		System.out.println("enter the fast_array element : ");
		for(int i=0;i<size;i++){
			arr[i]=sc.nextInt();
		}
		return arr;
	}

	public int[] margeArray(int a[], int b[]){
		int s=a.length+b.length;
		int[] arr=new int[s];
		for(int j=0;j<s;j++){
			if(j<a.length){
				arr[j]=a[j];
			}
			else{
				arr[j]=b[j-a.length];
			}
		}
		return arr;
	}

	public void displayArray(int nums[]){
		System.out.println("the array elements are : ");
		for(int n: nums){
			System.out.print(n+"\t");
		}
	}
	public static void main(String args[]){
		Q5 ob=new Q5();
		Scanner sc=new Scanner(System.in);
		System.out.print("please enter the fast array size : ");
		int size1=sc.nextInt();
		int[] a1=ob.readArray(size1);
		System.out.print("please enter the second array size : ");
		int size2=sc.nextInt();
		int[] a2=ob.readArray(size2);
		int[] mrg=ob.margeArray(a1,a2);
		System.out.println("the merge array is : ");
		ob.displayArray(mrg);	
	}
}