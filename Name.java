public class Name {
    int id;
    String name;

    void display(){
          System.out.println(id+" "+name);
    }

    public static void main(String[] args) {
        Name s1= new Name();
        s1.name= "name";
        s1.id= 15;
        s1.display();
    }
}
