
package basicjava;

public class Dog {
    String name;
    String color;
    Dog(String dogName, String dogColor){
        name=dogName;
        color=dogColor;
        
    }
    void display(){
        System.out.println("Dog's Name:" +name);
        System.out.println("Dog's Color:" +color) ;
    }
    public static void main(String[]args){
        Dog myDog= new Dog("Buddy","Brown");
        myDog.display();
        
        
        
    }
    
}
