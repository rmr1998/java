
public class Main01 {
    public static class student {
        String school = "ABC School";
        String name;

        void show() {
            System.out.println(school);
            System.out.println(name);
        }
    }

    public static void main(String[] args) {
        student s1 = new student();
        student s2 = new student();

        s1.name = "Rahul";
        s2.name = "Anita";

        s1.show();
        s2.show();
    }
}