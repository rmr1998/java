package inheritance;

class multilevel {
    public static class Animal{
    void eat(){
        System.out.println("Eating...");
    }
}


public static class Dog extends Animal{
    void bark(){
        System.out.println("barking...");
    }
}
                                           
public static class Puppy extends Dog{
    void weep(){
        System.out.println("Weeping...");
    }
}

public static void main(String[] args){
    Puppy p = new Puppy();
    p.eat();
    p.bark();
    p.weep();
}
}