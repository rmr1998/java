package inheritance;

class DomesticAnimal {
       public static class Animal{
    void sound(){
        System.out.println("cow makes sound");
      } 
    }

    public static class Dog extends Animal{
        void bark(){
            System.out.println("Dog barks");
        }
    } 
     
    public static class Cat extends Animal{
        void meow(){
            System.out.println("Cat meows");
        }
    }

    public static void main(String[] args) {
        Dog d= new Dog();
        d.sound();
        d.bark();
        Cat c=new Cat();
        c.sound();
        c.meow();
    }

}
