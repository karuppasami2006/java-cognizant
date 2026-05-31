import java.util.*;
public class Grade_Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter value between 0 and 100:");
        int n=sc.nextInt();
        if(n>=90 && n<=100)
        {
            System.out.println("Grade A");
        }
        else if(n>=80 && n<=89)
        {
            System.out.println("Grade B");
        }
        else if(n>=70 && n<=79)
        {
            System.out.println("Grade C");
        }
        else if(n>=60 && n<=69)
        {
            System.out.println("Grade D");
        }
        else if(n<60)
        {
            System.out.println("Grade F");
        }
        else{
            System.out.println("invalid input");
        }
    }
}
