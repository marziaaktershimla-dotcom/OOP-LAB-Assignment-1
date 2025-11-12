
package basicjava;

public class Book {
    
  
    String title;
    String author;
    double price;

    Book() {
        title = "Unknown";
        author = "Unknown";
        price = 0.0;
    }

    Book(String title, String author) {
        this.title = title;
        this.author = author;
        price = 0.0; 
    }

 
    Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

   
    void display() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: $" + price);
        System.out.println("----------------------");
    }

 
    public static void main(String[] args) {
        
        Book book1 = new Book();
        book1.display();

        
        Book book2 = new Book("Java Basics", "John Doe");
        book2.display();

        
        Book book3 = new Book("Advanced Java", "Jane Smith", 29.99);
        book3.display();
    }
}

    

