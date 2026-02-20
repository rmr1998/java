import java.io.FileWriter;
import java.io.IOException;

public class ordersystem {
    public static void main(String[] args) {
        FileWriter  writer = new FileWriter("orders.txt",true);

        String orderId = "ORD102";
        String product = "Laptop";
        int price = 58500;

        writer.write(orderId+","+product+","+price+"\n");
        writer.close();
        System.out.println("Order saved."); 
    }
}
