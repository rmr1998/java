package inheritance;

public class StudentsResult {
    
    public static class Student{
     void sound(){
        System.out.println("Animal makes a sound");
     }

    }
    public static class Emp extends Student{

        void bark(){
            System.out.println("Dog barks!");
    }

    }
    public static void main(String[] args) {
        Emp emp1=new Emp();
        emp1.bark();
        emp1.sound();
    }
}
