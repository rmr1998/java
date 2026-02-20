import java.util.*;
public class Employee {
    public static void main(String[] args) {
        Scanner scn =new Scanner(System.in);

        int emp_id=0;
        double emp_sal=0;
        String emp_name=null;
        String emp_position=null;

        System.out.println("enter emp_id:");
        emp_id = scn.nextInt();

        scn.nextLine();
        
        System.out.println("Enter your name:");
        emp_name = scn.next();

        System.out.println("Enter your salary:");
        emp_sal=scn.nextDouble();

        scn.nextLine();

        System.out.println("Enter your position");
        emp_position = scn.next();

        scn.close();

        System.out.printf("\n your student id is: %d",emp_id);
        System.out.printf("\n your name is:%s",emp_name);
        System.out.printf("\n your salary is:%.2f",emp_sal);
        System.out.printf("\n your grade is:%s",emp_position);


    }
}
