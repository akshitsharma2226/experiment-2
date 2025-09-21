import java.util.Scanner;

public class Vowel {
    public static void main(String[] args) {
System.out.println("Akshit sharma 24csu363");

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a character: ");
        char ch = sc.next().charAt(0);

        
     System.out.println("Himanshu Saini , 24csu350");   ch = Character.toLowerCase(ch);

        if (ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u') {
            System.out.println("Vowel");
        } else {
            System.out.println("Consonant");
        }

        sc.close();
    }
}
