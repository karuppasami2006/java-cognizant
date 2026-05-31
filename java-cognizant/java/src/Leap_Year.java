import java.util.*;
public class Leap_Year {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the Year :");
        int n=sc.nextInt();
        if((n%400==0) ||( n%4 ==0 && n%100 !=0)){
            System.out.println(n+"Is a Leap Year");
        }
        else{
            System.out.println(n+"Is not a Leap Year");
        }
    }
}
