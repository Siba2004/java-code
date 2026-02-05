/*You are designing a triage system for a hospital's emergency room, where patients are
prioritized based on the severity of their condition. 
Define a Patient class with properties name and severity (integer, where a lower number 
means more severe). Create a PriorityQueue to store patients, ordered by severity.
 Add 5 patients to the queue. Display the patients in order of severity 
 (highest severity first). Remove the most critical patient
and display the remaining patients.*/
import java.util.PriorityQueue;

class Patient implements Comparable<Patient> {
    String name;
    int severity;

    public Patient(String name, int severity) {
        this.name = name;
        this.severity = severity;
    }

    // Patients with lower severity values are more critical
    @Override
    public int compareTo(Patient other) {
        return Integer.compare(this.severity, other.severity);
    }

    @Override
    public String toString() {
        return name + " (Severity: " + severity + ")";
    }
}

public class Q8{
    public static void main(String[] args) {
        PriorityQueue<Patient> triageQueue = new PriorityQueue<>();

        // Add 5 patients to the queue
        triageQueue.offer(new Patient("Alice", 3));
        triageQueue.offer(new Patient("Bob", 1));
        triageQueue.offer(new Patient("Charlie", 4));
        triageQueue.offer(new Patient("Diana", 2));
        triageQueue.offer(new Patient("Ethan", 5));

        // Display patients in order of severity
        System.out.println("Patients in order of severity:");
        PriorityQueue<Patient> tempQueue = new PriorityQueue<>(triageQueue);
        while (!tempQueue.isEmpty()) {
            System.out.println(tempQueue.poll());
        }

        // Remove the most critical patient (lowest severity)
        triageQueue.poll();

        // Display remaining patients
        System.out.println("\nRemaining patients after removing the most critical:");
        tempQueue = new PriorityQueue<>(triageQueue);
        while (!tempQueue.isEmpty()) {
            System.out.println(tempQueue.poll());
        }
    }
}

/*import java.util.Scanner;
import java.util.*;
import java.util.PriorityQueue;

class Hospital{
	String name;
	int severity;
	Hospital(String name,int severity){
		this.name=name;
		this.severity=severity;
	}
	void display(){
		System.out.println("Name : "+this.name+" severity : "+this.severity);
	}
}
class TaskComparator implements comparator<Hospital>{
	@Override
	public int compare(Hospital h1,Hospital h2){
		if(h1.priority>h2.priority){
			return 1;
		}
		else if(h1.priority<h2.priority){
			return -1;
		}
		else{
			return 0;
		}
	}
}
class Q8{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		TaskComparator comparator=new TaskComparator();
		PriorityQueue<String,Integer> nums=new PriorityQueue<>(comparator);
		System.out.println("enter how many number of patient you want to enter : ");
		int n=Integer.parseInt(sc.nextLine());
		for(int i=0;i<n;i++){
			System.out.println("enter the name of patient : ");
			String name=sc.nextLine();
			System.out.println("enter the severity : ");
			int severity=Integer.parseInt(sc.nextLine());
			nums.add(name,severity);
		}
		while(nums.size()>0){
			Hospital h=new Hospital();
			h.display();
		}
		System.out.println("after removing critical patient : ");
		nums.poll();
		System.out.println(nums);
	}
}*/