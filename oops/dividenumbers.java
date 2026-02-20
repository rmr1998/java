package oops;
import java.util.Scanner;
public class dividenumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter numerator:");
        int numerator = sc.nextInt();

        System.out.print("Enter denominator");
        int denominator = sc.nextInt();

           try {
            // Attempt to divide
            int result = numerator / denominator;
            System.out.println("Result: " + result);
        } 
        catch (ArithmeticException e) {
            // Handle division by zero
            System.out.println("Error: Cannot divide by zero!");
        }
        finally {
            System.out.println("Program execution completed.");
            sc.close();
        }
    }
}
