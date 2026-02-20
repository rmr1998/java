package inheritance;

class Vehicle {
     public static class vehicle {
        void type(){
            System.out.println("types of vehicles");
        }
     }
     public static class car extends vehicle {
         void trans(){
            System.out.println("Car is a four wheeler");
         }
     }
       public static void main(String[] args) {
            car c1=new car();
            c1.type();
            c1.trans();
       }
    
}
