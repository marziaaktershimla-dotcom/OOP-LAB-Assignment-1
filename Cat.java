
package basicjava;

public class Cat {
    String name;
    int age;
    public Cat() {
        name= "Unknown";
        age=0;
       
    }
   public static void main(String[]args){
        Cat myCat= new Cat();
        System.out.println("Cat name:" +myCat.name);
        System.out.println("Cat age:" +myCat.age);
    }
}
