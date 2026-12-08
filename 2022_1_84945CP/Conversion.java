import java.util.Scanner;
public class Conversion {

	public static void main(String[] args) {
		Scanner Scan = new Scanner(System.in);
		System.out.println("Enter Fahreinheit value:");
		double f = 0;
		
		f = Scan.nextDouble();
		double c = (5.0/9.0) * (f-32);
		System.out.println(c);
		
		Scan.close();
	}

}
