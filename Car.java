public class Car {
    String brand;
    String model;
    int year;

    Car(String brand,String model,int year){
         this.brand = brand;
         this.model = model;
         this.year = year;
    }
    void displayDetails(){
        System.out.println("Brand:"+brand);
        System.out.println("Model:"+model);
        System.out.println("Year:"+year);
        System.out.println("--------------");
    }
    public static void main(String[] args) {
        Car c1=new Car("Toyota","Camry",2022);
        Car c2=new Car("Tesla","Model S",2023);
        c1.displayDetails();
        c2.displayDetails();
    }
}
