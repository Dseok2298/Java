import java.util.Scanner;

abstract class Shape{
	private Shape next;
	public Shape() {next = null;}
	public void setNext(Shape obj) {next=obj;}
	public Shape getNext(){return next;}
	public abstract void draw();
}

class Line extends Shape{
	public void draw() {
		System.out.println("line");
	}
	
}

class Circle extends Shape{
	public void draw() {
		System.out.println("Circle");
	}
}

class Rect extends Shape{
	public void draw() {
		System.out.println("Rect");
	}
}

public class GraphicEditor {
	public static void print() {
		
	}
	public static void insert() {}
	public static void delete() {
	}
	public static void run() {
		 Scanner scanner = new Scanner(System.in);
	        Shape h1 = null;   
	        Shape h2 = null;   

	        while (true) {
	        	int menu;
	        	Shape shape =null;
	        	System.out.print("삽입(1), 삭제(2), 모두 보기(3), 종료(4)>> ");
	        	menu = scanner.nextInt();
	        	switch(menu) {
	        	case 1:  
	        		System.out.print("Line(1), Rect(2), Circle(3)>> ");
	        		int choice=scanner.nextInt();
	        		switch(choice) {
	        		case 1: shape = new Line();
	        				break;
	        		case 2: shape = new Rect();
	        				break;
	        		case 3: shape = new Circle();
	        				break;	
	        		}
	        	case 2:
	        	case 3:
	        	case 4: System.out.println("Beauty Graphic Editor를 종료합니다"); return;
	        	}
	           
	     

	           
	        }

	        System.out.println("\n그린 도형들:");
	        Shape current = head;
	        while (current != null) {
	            current.draw();
	            current = current.getNext();
	        }

	        scanner.close();
	    }
	}
	public static void main(String[] args) {
			run();
	
	

}
