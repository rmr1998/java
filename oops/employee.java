package oops;

public class employee {
    int id;
    String name;

    employee(int id,String name){
        this.id = id;
        this.name = name;
    }

    void display(){
        System.out.println("ID:"+id);
        System.out.println("Name:"+name);
    }

    public static void main(String[] args) {
        employee e1 = new employee(101,"Rahul");
        e1.display();
    }
}
 