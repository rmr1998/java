package inheritance;

class superkeyword {
    public static class person {
        String name;

    person(String name){
        this.name=name;
    }

        void display() {
            System.out.println("Person name:" + name);
        }
    }

    public static class Employee extends person {
        int age;

        Employee(String name,int age) {
            super(name);
            this.age=age;
        }

        void show() {
            super.display();
            System.out.println("Employee name:" + name);
            System.out.println("Employee age:" + age);
        }
    }

    public static void main(String[] args) {
        Employee emp = new Employee("ebi",19);
        emp.display();
    }
}