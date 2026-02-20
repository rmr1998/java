public class Main {
    private int id;
    private String name;
    private double salary;


    Main (int id,String name,double salary){
        this.id=id;
        this.name=name;
        this.salary=salary;
    }

    public double getSalary(){
        return salary;
    }

    public void getSalary(double salary){
        this.salary=salary;
    }

    void displayEmployee(){
        System.out.println("Id:"+id);
        System.out.println("Name:"+name);
        System.out.println("Salary:"+salary);
    }
        public static void main(String[] args){
            Main emp=new Main(101,"Rahul",45000);
            emp.displayEmployee();
        }
    
}
