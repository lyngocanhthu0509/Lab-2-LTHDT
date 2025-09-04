package iuh.fit.se;
 import java.util.Scanner;

public class TestRectangle {
 public static void main (String[] args) {
	 Scanner scanner = new Scanner(System.in);
 
	 try {
		 System.out.print("Lenght = ");
		 double length = scanner.nextDouble();
		 
		 System.out.print("Width = ");
		 double width = scanner.nextDouble();
		 
		 Rectangle rect = new Rectangle(length,width);
		 
		 System.out.println("Perimeter =  " + rect.getPerimeter());
         System.out.println("Area =  " + rect.getArea());
	 } catch (IllegalArgumentException e) {
		 System.out.println("Lỗi: " + e.getMessage());
	 }
	 scanner.close();
 }
}
