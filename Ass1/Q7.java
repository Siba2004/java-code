class Q7{
	public static void main(String args[]){
		int num=6374,rev=0;
		while(num!=0){
			rev*=10;
			rev+=(num%10);
			num/=10;
		}
		System.out.println("the reverse of the number is "+rev);
	}
}