public class Calculator {
    void greet() {
        System.out.println("Welcome to the Calculator Program!");
    }


int add(int a,int b) {
    return a+b;
}

int subtract(int a,int b){
    return a-b;
}

double add(double a,double b){
    return a+b;
}

public static void main(String[] args) {
    Calculator calc=new Calculator();
    calc.greet();
    int sum=calc.add(10,20);
    System.out.println("Sum(int):"+sum);
    double sumDouble=calc.add(5.5,4.5);
    System.out.println("Sum(double):"+sumDouble);
    int difference=calc.subtract(30,15);
    System.out.println("Difference:"+difference);
}
}