/*5. Create a LinkedList to store 5 color names and perform the following operations. Display
the linked list after each operation.
a. Insert one more color in front.
b. Insert a color in 3rd position.
c. Replace the 2nd index color with another color name.
d. Remove the color from the 4th index
e. Display the first and last color name
f. Remove the first and last colors.*/
import java.util.Scanner;
import java.util.LinkedList;
import java.util.*;

class Q5{
	public static void main(String[] args) {
		LinkedList<String> color=new LinkedList<>();
		color.add("Blue");
		color.add("Green");
		color.add("Red");
		color.add("White");
		color.add("Yellow");

		System.out.println("the list of color : "+color);
		System.out.print("Insert one more color in front : ");
		color.addFirst("Gray");
		System.out.println(color);
		System.out.print("Insert one more color in 3rd position : ");
		color.add(2,"Black");
		System.out.println(color);
		System.out.print("Replace the 2nd index color with another color name : ");
		color.set(2,"Pink");
		System.out.println(color);
		System.out.print(" Remove the color from the 4th index : ");
		color.remove (4);
		System.out.println(color);
		System.out.println("display first color : "+color.getFirst());
		System.out.println("dispaly last color : "+color.getLast());
		System.out.print("Remove the first and last color : ");
		color.removeFirst();
		color.removeLast();
		System.out.print(color);
	}
}