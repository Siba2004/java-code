abstract class Shape {
	Int sideOne, sideTwo;
	Shape(int sideOne, int sideTwo) {
		this.sideOne = sideOne;
		this.sideTwo = sideTwo;
		System.out.println("shape created with sides: "+ sideOne + "," + sideTwo);
	}
	abstract void setData(int sideOne, int sideTwo);
	abstract double calculateArea();
}
class Rectangle extends Shape {
	Rectangle(int sideOne, int sideTwo) {
		Super(sideOne, sideTwo);
	}
	Void setData(int sideOne, int sideTwo) {
		this.sideOne = sideOne;
		this.sideTwo = sideTwo;
	}
	Double calculateArea() {
		return sideOne * sideTwo;
	}
}
class Triangle extends Shape {
	Triangle(int sideOne, int sideTwo) {
		Super(sideOne, sideTwo);
	}
	Void setData(int sideOne, int sideTwo) {
		this.sideOne = sideOne;
		this.sideTwo = sideTwo;
	}
	Double calculateArea() {
		return 0.5 * sideOne * sideTwo;
	}
}
class Q6{
	public static void main(String[] args) {
		Shape e=new Shape(5,6);
		e.setData(5,6);
		e.calculateArea();	
		Rectangle m=new Rectangle(3,4);
		m.setData(3,4);
		m.calculateArea();
		Triangle d=new Triangle(5,5);
		d.setData(5,5);
		d.calculateArea();	
	}
}