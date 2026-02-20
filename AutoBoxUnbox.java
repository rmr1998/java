public class AutoBoxUnbox {
    public static void main(String[] args) {
        int a=50;
        Integer obj=a;
        int b=obj;

        System.out.println("Boxed:"+obj);
        System.out.println("Unboxed:"+b);
    }
}

