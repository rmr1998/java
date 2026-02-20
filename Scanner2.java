import java.util.*;
public class Scanner2 {
    
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);

        System.out.println("Enter your student_id:");
        int stu_id=sc.nextInt();

        sc.nextLine();

        System.out.println("Enter your name:");
        String name=sc.nextLine();

        System.out.println("Enter your mark:");
        double mark=sc.nextDouble();

        sc.nextLine();

        System.out.println("Enter grade:");
        String grade = sc.next();

        sc.close();

        System.out.printf("\n your student id is: %d",stu_id);
        System.out.printf("\n your name is:%s",name);
        System.out.printf("\n your mark is:%.2f",mark);
        System.out.printf("\n your grade is:%s",grade);
    }
}
