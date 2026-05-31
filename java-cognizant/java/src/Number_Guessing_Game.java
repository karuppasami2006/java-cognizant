import java.util.*;
public class Number_Guessing_Game {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random r = new Random();
        int n = r.nextInt(101);
        int a = 0;
        while (a != n) {
            System.out.println("Enter the Guess Number:");
            a = sc.nextInt();
            if (a < n) {
                System.out.println("Guess is too low");
            } else if (a > n) {
                System.out.println("Guess is too high");
            } else if (a == n) {
                System.out.println("Guess is correct");
            }
        }
    }
}
