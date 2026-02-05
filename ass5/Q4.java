class Product{
	String productName;
	double price;
	Product(String productName ,double price){
		this.productName=productName;
		this.price=price;
	}
	public void displayDetails(){
		System.out.println("Product Name : "+this.productName);
		System.out.println("Product price : "+this.price);
	}
}
class Electronics extends Product{
	String brand;
	int WarrantyPeriod;
	Electronics(String productName,double price,String brand,int WarrantyPeriod){
		super(productName,price);
		this.brand=brand;
		this.WarrantyPeriod=WarrantyPeriod;
	}
	public void displayDetails(){
		super.displayDetails();
		System.out.println("Brand name : "+this.brand);
		System.out.println("Warranty type : "+this.WarrantyPeriod);
	}
}
class Clothing extends Product{
	String size;
	String material;
	Clothing(String productName,double price,String size,String material){
		super(productName,price);
		this.size=size;
		this.material=material;
	}
	public void displayDetails(){
		super.displayDetails();
		System.out.println("cloth Size : "+this.size);
		System.out.println("Cloth material : "+this.material);

	}
}
class Q4{
	public static void main(String[] args) {
		Product e=new Product("pen",5000.99);
		e.displayDetails();
		Electronics m=new Electronics("ball",1122.36,"viky",2);
		m.displayDetails();
		Clothing d=new Clothing("sirt",550.63,"XXL","cutern");
		d.displayDetails();
	}
}