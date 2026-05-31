import java.util.*;
public class Recursive_Fibonacci   {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a positive number : ");
        int n=sc.nextInt();
        Recursive_Fibonacci RF= new Recursive_Fibonacci();
        System.out.println(RF.recursive(n));
    }
    int recursive(int n){
        if(n==0){
            return 0;
        }
        else if(n==1){
            return 1;
        }
        else{
           return recursive(n-1)+recursive(n-2);
        }
    }
}
