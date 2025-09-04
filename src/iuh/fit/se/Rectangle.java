package iuh.fit.se;

public class Rectangle {
 private double length;
 private double width;
 //Constructor
 public Rectangle() {}
 public Rectangle(double length, double width) {
	 if (length <= 0 || width <= 0) {
         throw new IllegalArgumentException("Length and width must be greater than 0");
     }
	 this.length = length;
	 this.width =width ;
 }
 
 public double getLength() {
	 return length;
 }
 
 public double getWidth() {
	 return width;
 }
 

public void setLength(double newVal) {
	if (newVal <= 0) {
		throw new IllegalArgumentException("Length must be greater than 0");
	}
	this.length = newVal;
}

public void setWidth(double newVal) {
	if (newVal <= 0) {
		throw new IllegalArgumentException("Width must be greater than 0 ");
	}
	this.width = newVal;
}
public double getArea() {
	return length * width;
}

public double getPerimeter() {
	return (length + width) * 2;
}
public String toString() {
	return "Hình chữ nhật [Chiều dài = " + length +
            ", Chiều rộng = " + width +
            ", Chu vi = " + getPerimeter() +
            ", Diện tích = " + getArea() + "]";
 }
}

