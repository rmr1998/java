import java.util.Scanner;
public class Simplecalculator {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter two numbers:");
        double a=sc.nextDouble();
        double b=sc.nextDouble();

        System.out.print("Choose operator(+,-,*,/)");
        char op=sc.next().charAt(0);

        switch(op) {
            case'+':System.out.println("Sum:"+(a+b));break;
            case'-':System.out.println("Difference:"+(a-b));break;
            case'*':System.out.println("Product:"+(a*b));break;
            case'/':System.out.println("Quotient:"+(a/b));break;
            default:System.out.println("Invalid operator.");
        
        }
    }
}
  