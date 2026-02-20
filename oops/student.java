package oops;

public class student {
    int id;
    String name;
    double marks;

    void display(){
    System.out.println("student id:"+id);
    System.out.println("student name:"+name);
    System.out.println("student marks:"+marks);
}   
   

    public static void main(String[] args) {
     student s1 = new student();

     s1.id=01;
     s1.name="Raja";
     s1.marks=90;

     s1.display();

    }
}      
