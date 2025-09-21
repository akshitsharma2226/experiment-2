import java.util.Scanner;

public class Quadratic {
    public static void main(String[] args) {
System.out.println("akshit sharma 24csu363");
        Scanner sc = new Scanner(System.in);

        
        System.out.print("Enter a: ");
        double a = sc.nextDouble();
        System.out.print("Enter b: ");
        double b = sc.nextDouble();
        System.out.print("Enter c: ");
        double c = sc.nextDouble();

       
        double d = b * b - 4 * a * c;

  
        if (d > 0) {
            System.out.println("Two real roots");
        } else if (d == 0) {
            System.out.println("One real root");
        } else {
            System.out.println("No real roots");
        }

        sc.close();
    }
}
