class Animal{
    void eat(){
        System.out.println("Animal eats food");
    }
}

class Dog extends Animal {
    void bark(){
        System.out.println("Dog barks");
    }
}

interface Pet{
    void play();
}

interface Guard{
    void protect();
}
class Puppy extends Dog implements Pet,Guard{
    public void play(){
        System.out.println("Puppy plays");
    }


public void protect(){
    System.out.println("Puppy protects the house");
}
}
public class main05 {
    public static void main(String[] args) {
        Puppy p = new Puppy();
        p.eat();
        p.bark();
        p.play();
        p.protect();
    }
}
