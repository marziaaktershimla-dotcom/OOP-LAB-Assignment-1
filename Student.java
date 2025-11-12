
package basicjava;

public class Student {
   
    int studentId;
    String studentName;
    char grade;

    Student() {
      
        this(0, "Unknown", 'N');
    }
    
    Student(int studentId, String studentName, char grade) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.grade = grade;
    }

   
    void display() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Student Name: " + studentName);
        System.out.println("Grade: " + grade);
        System.out.println("----------------------");
    }

 
    public static void main(String[] args) {
       
        Student student1 = new Student();
        student1.display();

        Student student2 = new Student(101, "Alice", 'A');
        student2.display();
    }
}

    

