class Q6{
	public static void main(String args[]){
		int a=4115,count=0;
		while(a!=0)
		{
			a/=10;
			count++;
		}
		System.out.println("the number of digits are "+count);
	}
}