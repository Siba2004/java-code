import java.util.Scanner;
import java.util.*;

class MinimumBalanceException extends Exception{
	MinimumBalanceException(String message){
		super(message);
	}
}
class Account{
	String Name;
	int acc_no;
	double balance;
	BankAccount(String Name,int acc_no,double balance){
		this.Name=Name;
		this.acc_no=acc_no;
		this.balance=balance;
	}
	void deposit(int amt){
		Scanner sc=new Scanner(System.in);
		System.out.print("entr the balance u want to deposit : ");
		double dep=Double.parseDouble(sc.nextLine());
		this.balance=amt+dep;
	}
	void withdraw(int amt){
		Scanner sc=new Scanner(System.in);
		System.out.print("enter the balance u want to withdraw : ");
		try{
			double with=Double.parseDouble(sc.nextLine());
			if(this.balance<500 && this.balance-with<500){
				throw new MinimumBalanceException("balance always greater than 500\n");
			}else{
				this.balance=amt-with;
			}
		}catch(Exception e){
			System.out.println(e);
		}
	}
	void transfer (Account acc1, Account acc2, int amt){
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the fast account balance : ")
		System.out.print("enter the balance u want to withdraw : ");
		try{
			double trans=Double.parseDouble(sc.nextLine());
			if(this.balance<500 && this.balance-trans<500){
				throw new MinimumBalanceException("balance can't less than 500 so can't transfer\n");
			}else{
				this.balance=amt-trans;
			}
		}catch(Exception e){
			System.out.println(e);
		}
	}
}
class Q4{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		System.out.println("enter your name : ");
		String name=sc.nextLine();
		System.out.println("enter your account number : ");
		int acnumber=Integer.parseInt(sc.nextLine());
		System.out.println("enter the balance : ");
		double balance=Double.parseDouble(sc.nextLine());
		System.out.println("enter the fast account balance : ");
		double acc1=Double.parseDouble(sc.nextLine());
		System.out.println("enter the second account balance : ");
		double acc2=Double.parseDouble(sc.nextLine());
		BankAccount ob=new BankAccount(name,acnumber,balance);
		System.out.println("enter your choic 1-withdraw,2-deposit : ");
		int n=Integer.parseInt(sc.nextLine());
		switch(n){
		case 1:
			ob.withdraw(balance);
			break;
		case 2:
			ob.deposit(balance);
			break;
		case 3:
			ob.transfer(acc1,acc2,balance);
			break;
		default :
			System.out.println("enter wrong choice : ");
		}
		ob.display();
	}			
}
