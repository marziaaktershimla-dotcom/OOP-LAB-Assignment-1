
package basicjava;

public class Rectangle {
    
    
    
    
    double length;
    double width;

 
    Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    
    Rectangle(Rectangle rect) {
        this.length = rect.length;
        this.width = rect.width;
    }

 
    void display() {
        System.out.println("Length: " + length);
        System.out.println("Width: " + width);
    }

    public static void main(String[] args) {
        
        Rectangle rect1 = new Rectangle(10.5, 7.2);
        System.out.println("Rectangle 1:");
        rect1.display();

      
        Rectangle rect2 = new Rectangle(rect1);
        System.out.println("\nRectangle 2 (copy of Rectangle 1):");
        rect2.display();
    }
}
    


    

