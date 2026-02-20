package inheritance;

public class Student {
    String name;
    int roll;

    Student(String name, int roll) {
        this.name = name;
        this.roll = roll;
    }

    void showDetails() {
        System.out.println("Name:" + name);
        System.out.println("Roll Number:" + roll);
    }
}

class Result extends Student {
    int marks1, marks2;

    Result(String name, int roll, int m1, int m2) {
        super(name, roll);
        this.marks1 = m1;
        this.marks2 = m2;
    }

    void ShowResult() {
        super.showDetails();
        int total = marks1 + marks2;
        System.out.println("Total Marks:" + total);
    }

    public static void main(String[] args) {
            Result r=new Result("Santhosh",101,85,90);
            r.ShowResult();
    }

 }