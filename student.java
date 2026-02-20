public class student {
    String name;
    int rollNo;
    int marks;

    student(String name,int rollNo,int marks){
        this.name=name;
        this.rollNo=rollNo;
        this.marks=marks;
    }

    void display(){
        System.out.println("Name:"+name);
        System.out.println("Roll No:"+ rollNo);
        System.out.println("Marks:"+marks);
        System.out.println("Result:"+(marks>=35?"Pass":"Fail"));
        System.out.println("--------------------");
    }

    public static void main(String[] args) {
        student s1 = new student("Sundar",101,78);
        student s2 = new student("Anbu",102,84);
        student s3 = new student("David",103,26); 

        s1.display();
        s2.display();
        s3.display();
    }
}
