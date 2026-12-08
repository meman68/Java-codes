import java.util.Scanner;

public class Accept_Input {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Enter an integer value:");
        int x = scan.nextInt();
        System.out.println(x);

        System.out.println("Enter a double value:");
        double y = scan.nextDouble();
        System.out.println(y);
        
        scan.nextLine(); 
        System.out.println("Enter a string:");
        String z = scan.nextLine();
        System.out.println(z);

        scan.close();
    }
}