package inheritance;

interface Printable{
    void print();
}

interface Showable{
    void show();
}

class hybrid {
    void message(){
        System.out.println("Class A method");
    }
    
}

class Demo extends hybrid implements Printable,Showable{
     public void print(){
        System.out.println("Printable interface");
     }


     public void show(){
        System.out.println("Showable interface");
     }

     public static void main(String[] args) {
        Demo d= new Demo();
        d.message();
        d.print();
        d.show();
     }
 }
