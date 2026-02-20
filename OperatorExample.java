public class OperatorExample{
    public static void main(String[] args){
        int a=10,b=3;

        System.out.println("Sum:"+(a+b));
        System.out.println("Remainder:"+(a%b));

        System.out.println("Is a<b?"+(a<b));

        boolean result=(a>b)&&(b<5);
        System.out.println("Logical AND result:"+result);

        a +=2; //assignment operator
        System.out.println("Updated a:"+a);

        a *=2; //assignment operator
        System.out.println("Updated a:"+a);

        System.out.println("a++ = " + a++);
        System.out.println("Now a = " + a);

        System.out.println("a&b="+(a&b));
    }
}