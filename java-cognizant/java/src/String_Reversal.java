import java.util.*;

public class String_Reversal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a String : ");
        String a = sc.nextLine();
        int b = a.length();
        for (int i = b - 1; i >= 0; i--) {
            System.out.print(a.charAt(i));
        }
    }
}
