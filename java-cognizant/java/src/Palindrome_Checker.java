import java.util.*;
public class Palindrome_Checker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a String : ");
        String a = sc.next();
        String pal = "";
        a = a.toLowerCase();
        a = a.replaceAll("[^a-zA-Z0-9]", "");
        int b = a.length();
        for ( int i = b-1; i >= 0; i--) {
            pal = pal+ a.charAt(i);
        }
        if(a.equals(pal)){
            System.out.println("Palindrome");
        }
        else{
            System.out.println("Not Palindrome");
        }
    }
}
