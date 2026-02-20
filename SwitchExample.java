public class SwitchExample{

    public static void main(String[] args){
        String choice = "add";
        int a=20,b=10;

        switch (choice) {
            case "add":
                int add=a+b;
                System.out.printf("\n add: %d + %d = %d",a,b,add);
                break;

            case "sub":

                int sub=a-b;
                System.out.printf("\n sub: %d - %d = %d",a,b,sub);
                break;

            default:
                System.out.println("enter a valid values");
                break;
        }
    }
}
