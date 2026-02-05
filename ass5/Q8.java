class Interface Calculator {
	Int add(int a, int b);
	Int sub(int a, int b);
	Int mul(int a, int b);
	Int div(int a, int b);
}
class DemoCalculator implements Calculator {
	public int add(int a, int b) {
		return a + b;
	}
	public int sub(int a, int b) {
		return a – b;
	}
	public int mul(int a, int b) {
		return a * b;
	}
	public int div(int a, int b) {
		return  a / b;
	}
}
