class employee01 {
        int id;
        String name;

        void display() {
            System.out.println(id+" " +name);
        }
}


public class Main1{
    public static void main(String[] args) 
    {
        employee01 e1 = new employee01();
        e1.id = 101;
        e1.name = "Rahul";

        e1.display();
    }
}
