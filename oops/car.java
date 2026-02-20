package oops;

public class car {
    String brand;
    String model;
    int price;
    
    void display(){
        System.out.println("Brand:"+brand);
        System.out.println("Model"+model);
        System.out.println("Price:"+price);
        System.out.println("----------------");

    }


    public static void Main(String[] args){
        car car1 = new car();
        car1.brand="BMW";
        car1.model="520d";
        car1.price=5000000;

        car car2 = new car();
        car2.brand="BMW";
        car2.model="720d";
        car2.price=7000000;

        car1.display();
        car2.display();

    }


}   

     
