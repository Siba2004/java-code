class Rectangle{
	int length;
	int breadth;
	public void inputData(int length,int breadth){
		this.length=length;
		this.breadth=breadth;
	}
	public int area(){
		return length*breadth;
	}
}
class Square extends Rectangle{
	int length;
	public void inputData(int length){
		this.length=length;
	}
	public int area(){
		return length*length;
	}
}
class Q2{
	public static void main(String[] args) {
		Rectangle r=new Rectangle();
		r.inputData(2,5);
		int x=r.area();
		Square s=new Square();
		s.inputData(6);
		int y=s.area();
		System.out.println("the area of Rectangle : "+x);
		System.out.println("the area of Square : "+y);
	}
}