import java.io.File;
import java.util.Scanner;
import java.io.FileNotFoundException;

public class resumereader {
    public static void main(String[] args) {
        try {
            File resume = new File("resume.txt");
            Scanner sc = new Scanner(resume);

            while (sc.hasNextLine()) {
                System.out.println(sc.nextLine());
            }
            sc.close();

        } catch (FileNotFoundException e) {
            System.out.println("Resume file not found!");
        }
    }
}
