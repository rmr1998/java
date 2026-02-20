public class Studenta  {
        int id;
        String name;

        void display(){
            System.out.println("Student ID:"+id);
            System.out.println("Student Name:"+name);
        }
        public static void main(String[] args) {
            Studenta s1 = new Studenta();

            s1.id = 101;
            s1.name = "Sundar";

            s1.display();
        }
}
